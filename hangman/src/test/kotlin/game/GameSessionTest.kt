package academy.game

import academy.dictionary.Difficulty
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class GameSessionTest {

    @Test
    fun `Given new session When created Then state is initial masked and zero mistakes`() {
        val s = GameSession("мама", Difficulty.EASY)

        val st = s.currentState()
        require(st is GameState.InProgress)

        assertEquals("****", st.maskedWord)
        assertEquals(0, st.mistakes)
        assertTrue(st.used.isEmpty())
        assertEquals(Difficulty.EASY.maxMistakes, st.remaining)
    }

    @Test
    fun `Given session When guess correct letter Then positions opened and mistakes not increased`() {
        val s = GameSession("мама", Difficulty.EASY)

        val r = s.guess("м")
        require(r is GuessResult.Correct)

        val st = s.currentState()
        require(st is GameState.InProgress)

        assertEquals(setOf(0, 2), r.revealedPositions.toSet())
        assertEquals("м*м*", st.maskedWord)
        assertEquals(0, st.mistakes)
        assertTrue('м' in st.used)
    }

    @Test
    fun `Given session When guess incorrect letter Then mistakes increased and mask unchanged`() {
        val s = GameSession("мама", Difficulty.EASY)

        val r = s.guess("с")
        require(r is GuessResult.Incorrect)

        val st = s.currentState()
        require(st is GameState.InProgress)

        assertEquals("****", st.maskedWord)
        assertEquals(1, st.mistakes)
        assertTrue('с' in st.used)
        assertEquals(Difficulty.EASY.maxMistakes - 1, st.remaining)
    }

    @Test
    fun `Given session When guess uppercase letter Then it is processed same as lowercase`() {
        val s = GameSession("окно", Difficulty.EASY)

        val r = s.guess("О")
        require(r is GuessResult.Correct)

        val st = s.currentState()
        require(st is GameState.InProgress)
        assertEquals("о**о", st.maskedWord)
        assertTrue('о' in st.used)
    }

    @Test
    fun `Given wrong length word for difficulty When creating session Then throws IllegalArgumentException`() {

        assertThrows<IllegalArgumentException> {
            GameSession("телевизор", Difficulty.EASY)
        }

        assertThrows<IllegalArgumentException> {
            GameSession("дом", Difficulty.HARD)
        }
    }

    @Test
    fun `Given session When mixing correct and incorrect Then state changes and finally Win`() {
        val s = GameSession("мама", Difficulty.EASY)

        s.guess("м")
        var st = s.currentState()
        require(st is GameState.InProgress)
        assertEquals("м*м*", st.maskedWord)
        assertEquals(0, st.mistakes)

        s.guess("с")
        st = s.currentState()
        require(st is GameState.InProgress)
        assertEquals("м*м*", st.maskedWord)
        assertEquals(1, st.mistakes)

        s.guess("а")
        val final = s.currentState()
        require(final is GameState.Win)
        assertEquals("мама", final.finalWord)
        assertEquals(1, final.mistakes)
    }

    @Test
    fun `Given session When input string length greater than one Then InvalidInput and state unchanged`() {
        val s = GameSession("мама", Difficulty.EASY)
        val before = s.currentState()
        require(before is GameState.InProgress)

        val r = s.guess("аб")
        require(r is GuessResult.InvalidInput)

        val after = s.currentState()
        require(after is GameState.InProgress)

        assertEquals(before.maskedWord, after.maskedWord)
        assertEquals(before.mistakes, after.mistakes)
        assertEquals(before.used, after.used)
    }

    @Test
    fun `Given session When max amount of mistakes Then state changed to Lose`(){
        val s = GameSession("Чебурек", Difficulty.HARD)
        val before = s.currentState()
        require(before is GameState.InProgress)
        s.guess("й")
        s.guess("щ")
        s.guess("ъ")
        s.guess("ы")
        s.guess("ь")
        s.guess("ё")
        val final = s.currentState()
        require(final is GameState.Lose)
        assertEquals(Difficulty.HARD.maxMistakes, final.mistakes)
    }
}
