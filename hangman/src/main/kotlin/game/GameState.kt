package academy.game


sealed class GameState(open val mistakes: Int){

    data class InProgress(
        val maskedWord: String,
        val used: Set<Char>,
        override val mistakes: Int,
        val remaining: Int,
    ): GameState(mistakes)

    data class Win(
        val finalWord: String,
        override val mistakes: Int,
        val used: Set<Char>,
    ): GameState(mistakes)

    data class Lose(
        val finalWord: String,
        override val mistakes: Int,
        val used: Set<Char>,
    ): GameState(mistakes)
}
