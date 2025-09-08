package academy

fun main(args: Array<String>) {
    when {
        args.size == 2 -> nonInteractiveMode(args[0], args[1])
        args.isEmpty() -> interactiveMode()
        else -> println("Use:")
            .also { println("  No Arguments - Interactive") }
            .also { println("  Two arguments - non-interactive mode") }
    }
}

fun nonInteractiveMode(hidden: String, guess: String) {
    val result = buildString {
        for (i in hidden.indices) {
            if (i < guess.length && guess[i] == hidden[i]) {
                append(hidden[i])
            } else {
                append('*')
            }
        }
        // Если угаданное слово короче
        for (i in guess.length until hidden.length) {
            append('*')
        }
    }

    println("$result;$guess")
}

fun interactiveMode() {
    print("Enter a cryptic wordвыаыва: ")
    val hidden = readlnOrNull()?.trim() ?: return

    print("Enter your guess: ")
    val guess = readlnOrNull()?.trim() ?: return

    nonInteractiveMode(hidden, guess)
}
