package academy.game

import academy.dictionary.Difficulty

data class GameConfig(
    val difficulty: Difficulty,
    val maxMistakes: Int = difficulty.maxMistakes,
){
    companion object{
        fun default(difficulty: Difficulty): GameConfig =
            GameConfig(difficulty = difficulty, maxMistakes = difficulty.maxMistakes)
    }
}
