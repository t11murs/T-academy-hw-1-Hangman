package academy.game

import academy.dictionary.Alphabet
import academy.dictionary.Difficulty
import academy.dictionary.HIDDEN_SYMBOL

class GameSession(
    rawAnswer: String,
    val difficulty: Difficulty
) {
    private val maxMistakes = difficulty.maxMistakes
    private val usedLetters = linkedSetOf<Char>() //чтоб были по порядку
    private var mistakes: Int = 0

    private val answer: String
    private val masked: CharArray

    fun getAnswer(): String {
        return answer
    }

    init {
        val normalized = Alphabet.normalize(rawAnswer)

        require(normalized.isNotEmpty()) {
            "Слово не может быть пустым"
        }
        require(Alphabet.allLetters(normalized)) {
            "Слово должно состоять только из русских букв"
        }
        require(normalized.length in difficulty.wordLengthRange) {
            "Длина слова должна быть в диапазоне ${difficulty.wordLengthRange.first}..${difficulty.wordLengthRange.last} " +
                "для сложности ${difficulty.name}"
        }

        answer = normalized
        masked = CharArray(answer.length) { HIDDEN_SYMBOL }
    }

    fun currentState(): GameState {
        val maskedWord = String(masked)
        return when {
            //Если открыли все слово, то победа
            maskedWord == answer -> GameState.Win(answer, mistakes, usedLetters)
            //если истратили все попытки, то поражение
            mistakes >= maxMistakes -> GameState.Lose(answer, mistakes, usedLetters)
            //иначе продолжаем играть
            else -> GameState.InProgress(
                maskedWord,
                usedLetters,
                mistakes,
                (maxMistakes - mistakes).coerceAtLeast(0)
            )
        }
    }

    fun isFinished(): Boolean = currentState() !is GameState.InProgress

    fun guess(rawInput: String): GuessResult {
        //проверяем не завершилась ли игра
        if(isFinished()){
            return GuessResult.InvalidInput("Игра завершена", currentState())
        }
        val text = Alphabet.normalize(rawInput.toString())

        //валидируем ввод
        if(text.length!= 1){
            return GuessResult.InvalidInput("Нужно ввести только одну букву", currentState())
        }

        // Чтоб был Char
        val ch = text[0]

        if(!Alphabet.isLetter(ch)){
            return GuessResult.InvalidInput("Разрешены только русские буквы", currentState())
        }
        // если все хорошо, то проверяем есть ли буква в слове
        return applyGuess(ch)
    }

    fun giveUp(): GameState {
        //просто скажем, что пользователь потратил все попытки и получим currentState
        mistakes = maxMistakes
        return currentState()
    }

    private fun applyGuess(ch: Char): GuessResult{
        // буква уже использовалась
        if(usedLetters.contains(ch)){
            return GuessResult.AlreadyTried(currentState())
        }
        // если нет, то добавим ее в сет
        usedLetters += ch

        val positions = mutableListOf<Int>()
        //пробегаемся по буквам в загаданном слове
        for(i in answer.indices){
            if(answer[i] == ch){
                masked[i] = ch
                positions += i
            }
        }
        // проверяем угадал ли букву
        return if(positions.isNotEmpty()){
            GuessResult.Correct(currentState(), positions,)
        }else{
            mistakes++
            GuessResult.Incorrect(currentState())
        }
    }
}

