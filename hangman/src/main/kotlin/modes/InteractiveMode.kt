package academy.client

import academy.dictionary.Alphabet
import academy.dictionary.Category
import academy.dictionary.Difficulty
import academy.dictionary.WordEntry
import academy.dictionary.Words
import academy.game.GameSession
import academy.game.GameState
import academy.game.GuessResult
import academy.hint.DefaultHintService
import academy.hint.HintService
import ui.AsciiHangman


//Сначала хотел сделать как object, но в ТЗ было написано подумать про несколько сессий, поэтому сделал класс,
// чтобы можно было создать несколько экземлпяров

class InteractiveMode(
    private val hints: HintService = DefaultHintService(),
) {
    //изначально игры еще нет, поэтому нул
    private var session: GameSession? = null
    private var currentEntry: WordEntry? = null

    fun getSession(): GameSession? {
        return session
    }


    fun start() {
        println()
        println("Игра Виселица")
        println("Команды:")
        println("/new - новая сессия")
        println("/hint - получить подсказку")
        println("/giveup - сдаться")
        println("/quit - закончить сессию")
        println("Проверить букву - просто ввести её")
        println()

        loop@ while (true) {
            val raw = readLine() ?: break@loop
            val line = raw.trim()

            try {
                when {
                    line.equals("/new", true) -> onNew()
                    line.equals("/quit", true) -> {
                        println("Выход, пока."); break@loop
                    }
                    line.equals("/hint", true) -> onHint()
                    line.equals("/giveup", true) -> onGiveUp()
                    line.isBlank() -> Unit
                    else -> onGuess(line)
                }
            } catch (e: IllegalArgumentException) {
                println("Ошибка: ${e.message}")
            } catch (e: Exception) {
                println("Неожиданная ошибка. Попробуйте ещё раз.")
            }
        }
    }

    private fun onNew() {
        val currentSession = session
        if (currentSession != null && !currentSession.isFinished()) {
            println("Игра уже идёт. Заверши её")
            return
        }

        val category = askCategoryOrRandom()
        val difficulty = askDifficultyOrRandom()

        val candidates = Words.WordList.asSequence()
            .filter { it.category == category }
            .filter { it.difficulty == difficulty }
            .toList()

        if (candidates.isEmpty()) {
            println("Нет слов с выбранной сложностью. Пиши /new")
            return
        }

        val entry = candidates.random()
        val newSession = try {
            GameSession(entry.value, difficulty)
        } catch (e: IllegalArgumentException) {
            println("Ошибка: ${e.message}")
            return
        }

        session = newSession
        currentEntry = entry

        println("Хорошей игры")
        println("Категория: ${entry.category.title}")
        println("Сложность: ${difficulty.name} (длина ${difficulty.wordLengthRange}, ошибок ${difficulty.maxMistakes})")
        draw()
    }

    private fun onHint() {
        val s = session ?: run { println("Нет активной игры. Пиши /new"); return }
        val text = try {
            currentEntry?.let { hints.textHint(it) }
        } catch (e: Exception) {
            "Подсказка недоступна"
        }
        println("Подсказка: $text")
        draw()
    }

    private fun onGiveUp() {
        val s = session ?: run {
            println("Нет активной игры. Пиши /new")
            return
        }
        if (s.isFinished()) {
            println("Игра уже завершена. /new — чтобы начать заново.")
            return
        }
        s.giveUp()
        draw()
        println("Вы сдались. /new — чтобы начать новую игру.")
    }

    private fun onGuess(input: String) {
        val s = session ?: run { println("Нет активной игры. Пиши /new"); return }
        if (s.isFinished()) {
            println("Игра уже завершена. /new — чтобы начать заново."); return
        }

        val result = try {
            s.guess(input)
        } catch (e: Exception) {
            println("Некорректный ввод")
            draw()
            return
        }

        when (result) {
            is GuessResult.InvalidInput -> println("Некорректный ввод: ${result.output}")
            is GuessResult.AlreadyTried -> println("Эта буква уже была.")
            is GuessResult.Correct -> println("Есть такая буква! Открыто: ${result.revealedPositions.size}")
            is GuessResult.Incorrect -> println("Нет такой буквы.")
        }
        draw()

        if (s.isFinished()) println("Игра завершена. Можешь начать новую: /new")
    }

    fun askDifficultyOrRandom(): Difficulty {
        println()
        println("Выберите сложность, иначе будет случайная")
        Difficulty.entries.forEachIndexed { i, d ->
            println("${i + 1}) ${d.name} — длина слов ${d.wordLengthRange}")
        }
        print("Введите цифру: ")
        val input = readLine()?.trim() ?: ""

        //Проверяем подходит ли введенная цифра иначе рандом
        input.toIntOrNull()?.let { idx ->
            if (idx in 1..Difficulty.entries.size) return Difficulty.entries[idx - 1]
        }
        return Difficulty.randomDifficulty()
    }

    fun askCategoryOrRandom(): Category {
        println()
        println("Выберите категорию, иначе будет случайная")
        Category.entries.forEachIndexed { i, c ->
            println("${i + 1}) ${c.name}")
        }
        println("Введите цифру: ")
        val input = readLine()?.trim() ?: ""
        //Проверяем подходит ли введенная цифра иначе рандом
        input.toIntOrNull()?.let { idx ->
            if (idx in 1..Category.entries.size) return Category.entries[idx - 1]
        }
        return Category.randomCategory()
    }

    private fun draw() {
        val s = session ?: run { println("Нет активной игры. Пиши /new"); return }
        val state = s.currentState()
        println()
        val difficulty = s.difficulty

        // защита от выхода за рамки
        val safeMistakes = state.mistakes.coerceIn(0, difficulty.maxMistakes)
        println(AsciiHangman.frameFor(safeMistakes, difficulty))

        when (state) {
            is GameState.InProgress -> {
                println("Слово: ${state.maskedWord}")
                println("Ошибок: ${state.mistakes} / ${difficulty.maxMistakes} (осталось: ${state.remaining})")
                println("Использованные буквы: ${state.used.joinToString(", ")}")
            }

            is GameState.Win -> {
                println("Победа! Слово: ${state.finalWord}")
                println("Ошибок: ${state.mistakes}")
                println("Использованные буквы: ${state.used.joinToString(", ")}")
            }

            is GameState.Lose -> {
                println("Поражение. Слово было: ${state.finalWord}")
                println("Ошибок: ${state.mistakes} / ${difficulty.maxMistakes}")
                println("Использованные буквы: ${state.used.joinToString(", ")}")
            }
        }
    }
}
