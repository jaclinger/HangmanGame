Hangman Game

Hangman Game is a simple text-based word guessing game written in Kotlin. Players try to guess a secret word one letter at a time. Each incorrect guess brings the Hangman figure closer to completion, and players have a limited number of guesses to reveal the word.

Instructions for Build and Use

Video demonstration: (you can add a link later if you make one)

Steps to build and/or run the software:

Ensure Kotlin is installed on your computer.

Open a terminal or PowerShell and navigate to the project folder.

Compile the program using:

C:\path\to\kotlinc Hangman.kt -include-runtime -d Hangman.jar

Run the program using:

java -jar Hangman.jar
Instructions for playing the game:

The program selects a secret word at random from a list.

You will see the word represented as underscores (_) for unguessed letters.

Guess one letter at a time by typing it when prompted.

Each incorrect guess brings the Hangman figure closer to completion.

You have 10 attempts before the Hangman is fully drawn and the game ends.

The game ends when you either:

Guess all letters correctly (You win!)

Run out of attempts (Game Over)

Development Environment

To recreate the development environment, you need:

Kotlin compiler (kotlinc) installed (latest version recommended)

Any text editor or IDE (VS Code, IntelliJ, etc.)

Command line terminal (Windows PowerShell, Command Prompt, macOS Terminal)

Useful Websites to Learn More

I found these resources helpful while developing this software:

Kotlin Official Documentation

Kotlin Tutorials on W3Schools

GeeksforGeeks Kotlin Tutorials

Future Work

Planned improvements for the Hangman game:

Add hundreds of words using a words.txt file instead of a hard-coded list

Add difficulty levels (easy, medium, hard) with more/less guesses

Implement a score system to track wins and losses

Add a hint system to reveal letters after several wrong guesses

Improve the ASCII Hangman graphics with more stages or animations
