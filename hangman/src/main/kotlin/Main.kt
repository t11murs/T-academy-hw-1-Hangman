package academy

import kotlin.system.exitProcess

fun main(args: Array<String>) {
    if (args.size != 2) {
        println("Unknown word")
        exitProcess(1)
    }

    val (targetWord, userInput) = args

    val normalizedTarget = targetWord.trim().lowercase()
    val normalizedInput = userInput.trim().lowercase()

    if (normalizedTarget == normalizedInput) {
        println("$normalizedInput;POS")
        exitProcess(0)
    }

    val result = StringBuilder()
    var matchFound = false

    for (i in normalizedInput.indices) {
        val inputChar = normalizedInput[i]
        if (i < normalizedTarget.length && inputChar == normalizedTarget[i]) {
            result.append(inputChar)
            matchFound = true
        } else if (inputChar in normalizedTarget) {
            result.append('*')
            matchFound = true
        } else {
            result.append('*')
        }
    }

    if (matchFound) {
        println("${result};NEG")
    } else {
        println("Unknown word")
    }

    exitProcess(0)
}
