import kotlin.random.Random

fun main() {

    val words = listOf("kotlin", "computer", "programming", "hangman", "developer",
    "algorithm", "variable", "function", "object", "class",
    "inheritance", "interface", "polymorphism", "encapsulation",
    "constructor", "string", "integer", "boolean", "array", "list")
    val secretWord = words.random()
    val guessedLetters = mutableSetOf<Char>()
    var attemptsLeft = 10

    val hangmanStages = arrayOf(
        """
           _______
          |      |
          |
          |
          |
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |
          |
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |      |
          |
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |     /|
          |
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |     /|\
          |
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |     /|\
          |     /
          |
        __|__
        """,
        """
           _______
          |      |
          |      O
          |     /|\
          |     / \
          |
        __|__
        """,
        """
           _______
          |      |
          |     (X)
          |     /|\
          |     / \
          |
        __|__
        """
    )

    println("Welcome to Hangman!")

    while (attemptsLeft > 0) {

        // Display the word with guessed letters
        var displayWord = ""
        for (letter in secretWord) {
            displayWord += if (guessedLetters.contains(letter)) letter else "_"
        }

        println("\nWord: $displayWord")
        println("Guessed letters: $guessedLetters")
        println("Attempts left: $attemptsLeft")
        
        // Show hangman stage
        val stageIndex = 10 - attemptsLeft
        if (stageIndex < hangmanStages.size) {
            println(hangmanStages[stageIndex])
        }

        // Check win condition
        if (!displayWord.contains("_")) {
            println("You win! The word was $secretWord")
            return
        }

        // Player guess
        print("Guess a letter: ")
        val guess = readLine()?.lowercase()?.firstOrNull()

        if (guess == null || !guess.isLetter()) {
            println("Invalid input.")
            continue
        }

        if (guessedLetters.contains(guess)) {
            println("You already guessed that letter.")
            continue
        }

        guessedLetters.add(guess)

        if (!secretWord.contains(guess)) {
            println("Wrong guess!")
            attemptsLeft--
        }
    }

    println("Game Over! The word was $secretWord")
    println(hangmanStages.last())
}