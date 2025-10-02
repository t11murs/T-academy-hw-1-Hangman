package ui

import academy.dictionary.Difficulty

object AsciiHangman {

    private val frames = listOf(
        """
          _______
         |/
         |
         |
         |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |
         |
         |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |
         |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |       |
         |       |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |      \|
         |       |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |      \|/
         |       |
         |
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |      \|/
         |       |
         |      /
        _|___
        """.trimIndent(),
        """
          _______
         |/      |
         |      (_)
         |      \|/
         |       |
         |      / \
        _|___
        """.trimIndent(),

        """
          _______
         |/      |
         |      (x)
         |      \|/
         |       |
         |      / \
        _|___
        """.trimIndent()
    )

    fun frameFor(mistakes: Int, difficulty: Difficulty): String {
        val maxMistakes = difficulty.maxMistakes
        if (mistakes <= 0) return frames[0]
        if (mistakes >= maxMistakes) return frames[8] // всегда финальный
        // сделал чтоб последний кадр всегда был с крестиком, но при этом поочередные кадры шли "плавно"
        val idx = (mistakes.toDouble() / maxMistakes.toDouble() * 7).toInt().coerceIn(1, 7)
        return frames[idx]
    }
}
