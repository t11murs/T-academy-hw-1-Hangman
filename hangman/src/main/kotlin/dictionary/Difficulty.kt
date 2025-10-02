package academy.dictionary

enum class Difficulty(
    val maxMistakes: Int = 7,
    val wordLengthRange: IntRange,
) {
    EASY(8, 3..6),
    MEDIUM(7, 5..9),
    HARD(6, 7..20);

    companion object{
        fun randomDifficulty(): Difficulty = entries.random()
    }
}
