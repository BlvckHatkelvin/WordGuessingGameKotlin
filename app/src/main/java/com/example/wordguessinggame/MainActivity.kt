package com.example.wordguessinggame

import android.os.Bundle
import android.widget.Button
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var wordDisplay: TextView
    private lateinit var livesDisplay: TextView
    private lateinit var keyboardLayout: GridLayout

    private val words = listOf("APPLE", "KOTLIN", "ANDROID", "HANGMAN", "RESPONSIVE", "BLOCKCHAIN")
    private var chosenWord = ""
    private var displayWord = mutableListOf<Char>()

    private var lives = 5

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        wordDisplay = findViewById(R.id.wordDisplay)
        livesDisplay = findViewById(R.id.livesDisplay)
        keyboardLayout = findViewById(R.id.keyboardLayout)

        startGame()
    }

    private fun startGame() {
        chosenWord = words.random()
        displayWord = MutableList(chosenWord.length) { '_' }
        lives = 5
        livesDisplay.text = lives.toString()
        updateWordDisplay()
        createKeyboard()
    }

    private fun updateWordDisplay() {
        wordDisplay.text = displayWord.joinToString(" ")
    }

    private fun createKeyboard() {
        keyboardLayout.removeAllViews()
        val letters = ('A'..'Z')
        for (letter in letters) {
            val btn = Button(this).apply {
                text = letter.toString()
                textSize = 18f
                setOnClickListener { handleGuess(letter, this) }
            }
            val params = GridLayout.LayoutParams()
            params.width = 0
            params.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
            btn.layoutParams = params
            keyboardLayout.addView(btn)
        }
    }

    private fun handleGuess(letter: Char, btn: Button) {
        btn.isEnabled = false
        var correct = false
        for (i in chosenWord.indices) {
            if (chosenWord[i] == letter) {
                displayWord[i] = letter
                correct = true
            }
        }
        if (!correct) {
            lives--
            livesDisplay.text = lives.toString()
        }
        updateWordDisplay()
        checkGameEnd()
    }

    private fun checkGameEnd() {
        if (!displayWord.contains('_')) {
            showEndDialog("🎉 You Win! The word was: $chosenWord")
        } else if (lives <= 0) {
            showEndDialog("💀 Game Over! The word was: $chosenWord")
        }
    }

    private fun showEndDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Game Over")
            .setMessage(message)
            .setPositiveButton("Restart") { _, _ -> startGame() }
            .setCancelable(false)
            .show()
    }
}
