package academy.game

sealed class GuessResult{
    data class Correct(
        val state: GameState,
        val revealedPositions: List<Int>
    ): GuessResult()

    data class Incorrect(
        val state: GameState
    ): GuessResult()

    data class AlreadyTried(
        val state: GameState
    ): GuessResult()

    data class InvalidInput(
        val output: String,
        val state: GameState
    ): GuessResult()
}

