package academy.dictionary

data class WordEntry(
    val value: String,
    val category: Category,
    val difficulty: Difficulty,
    val hint: String
) {
    val normalized: String = value.trim().lowercase()
}
