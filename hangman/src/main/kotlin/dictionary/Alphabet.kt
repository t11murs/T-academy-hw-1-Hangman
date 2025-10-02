package academy.dictionary

const val HIDDEN_SYMBOL: Char = '*'

object Alphabet {
    private val letters: Set<Char> = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя"
        .map{it.lowercaseChar()}
        .toSet()

    fun normalize(word: String): String = word.trim().lowercase()

    fun isLetter(char: Char): Boolean = letters.contains(char)

    fun allLetters(word: String): Boolean {
        for( char in word)
            if(!isLetter(char)) return false
        return true
    }
}
