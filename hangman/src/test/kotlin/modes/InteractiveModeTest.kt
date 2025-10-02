package modes

import academy.client.InteractiveMode
import academy.dictionary.Category
import academy.dictionary.Difficulty
import academy.dictionary.WordEntry
import academy.dictionary.Words
import academy.game.GameState
import academy.hint.HintService
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.junit5.JUnit5Asserter.fail
import org.junit.jupiter.api.Assertions

private class CountingHintService : HintService {
    var calls = 0
    var lastEntry: WordEntry? = null
    override fun textHint(entry: WordEntry): String {
        calls += 1
        lastEntry = entry
        return "HINT"
    }
}

class InteractiveModeTest {

    private lateinit var oldIn: java.io.InputStream
    private lateinit var oldOut: PrintStream

    @BeforeEach
    fun backupStd() {
        oldIn = System.`in`
        oldOut = System.out
        System.setOut(PrintStream(ByteArrayOutputStream()))
    }

    @AfterEach
    fun restoreStd() {
        System.setIn(oldIn)
        System.setOut(oldOut)
    }

    @Test
    fun `Given category and difficulty When start new Then selected word comes from filtered list`() {
        val (category, difficulty, candidates) = findFirstPairWithCandidates()
        val catIdx = Category.entries.indexOf(category) + 1
        val diffIdx = Difficulty.entries.indexOf(difficulty) + 1

        val input = "/new\n$catIdx\n$diffIdx\n/quit\n"
        System.setIn(ByteArrayInputStream(input.toByteArray()))

        val mode = InteractiveMode(CountingHintService())
        mode.start()

        val session = mode.getSession()
        assertNotNull(session, "Сессия должна быть создана")

        val answer = session?.getAnswer()
        val candidatesNormalized = candidates.map { it.trim().lowercase() }.toSet()

        assertTrue(answer in candidatesNormalized, "Выбранное слово должно быть из нужной выборки")
    }

    @Test
    fun `Given running game When input length greater than one Then state remains unchanged`() {
        val (category, difficulty, _) = findFirstPairWithCandidates()
        val catIdx = Category.entries.indexOf(category) + 1
        val diffIdx = Difficulty.entries.indexOf(difficulty) + 1

        val input = "/new\n$catIdx\n$diffIdx\nаб\n/quit\n" // опечатка из 2 букв
        System.setIn(ByteArrayInputStream(input.toByteArray()))

        val mode = InteractiveMode(CountingHintService())
        mode.start()

        val session = mode.getSession()
        val st = session?.currentState()
        require(st is GameState.InProgress)

        val answer = session.getAnswer()
        assertEquals("*".repeat(answer.length), st.maskedWord)
        assertEquals(0, st.mistakes)
        assertTrue(st.used.isEmpty())
    }


    @Test
    fun `Given session When guess uppercase letter Then it is processed same as lowercase`() {
        val (category, difficulty, _) = findFirstPairWithCandidates()
        val catIdx = Category.entries.indexOf(category) + 1
        val diffIdx = Difficulty.entries.indexOf(difficulty) + 1

        val oldIn = System.`in`
        val input = "/new\n$catIdx\n$diffIdx\nА\n/quit\n" // верхний регистр
        System.setIn(ByteArrayInputStream(input.toByteArray()))

        val mode = InteractiveMode(CountingHintService())
        mode.start()

        val session = mode.getSession()
        requireNotNull(session)
        val state = session.currentState()

        val used: Set<Char> = when (state) {
            is GameState.InProgress -> state.used
            is GameState.Win -> state.used
            is GameState.Lose -> state.used
        }

        assertTrue('а' in used, "Ожидаем, что 'А' нормализована в 'а' и попала в used")
    }


    @Test
    fun `Given session When hint requested Then hint service is invoked once`() {
        val (category, difficulty, _) = findFirstPairWithCandidates()
        val catIdx = Category.entries.indexOf(category) + 1
        val diffIdx = Difficulty.entries.indexOf(difficulty) + 1

        val fakeHints = CountingHintService()

        val input = "/new\n$catIdx\n$diffIdx\n/hint\n/quit\n"
        System.setIn(ByteArrayInputStream(input.toByteArray()))

        val mode = InteractiveMode(fakeHints)
        mode.start()

        Assertions.assertEquals(1, fakeHints.calls, "Подсказка должна быть вызвана ровно один раз")
        assertNotNull(fakeHints.lastEntry, "Сервис должен получить WordEntry")
    }

    //упрощает жизнь
    private fun findFirstPairWithCandidates(): Triple<Category, Difficulty, Set<String>> {
        for (c in Category.entries) {
            for (d in Difficulty.entries) {
                val cand = Words.WordList
                    .filter { it.category == c && it.difficulty == d }
                    .map(WordEntry::value)
                    .toSet()
                if (cand.isNotEmpty()) return Triple(c, d, cand)
            }
        }
        fail("В Words.WordList нет ни одной пары Category + Difficulty с кандидатами")
    }

}
