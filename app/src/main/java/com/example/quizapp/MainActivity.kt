package com.example.quizapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

// Question data class
data class Question(
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

class MainActivity : AppCompatActivity() {

    private lateinit var questionTextView: TextView

//    This means you're declaring a TextView variable called questionTextView
    private lateinit var feedbackTextView: TextView
    private lateinit var optionButtons: List<Button>
    private lateinit var nextButton: Button
    private lateinit var trackScoreButton: Button
//    lateinit means you'll connect these views later (probably in onCreate() using findViewById()).

    private val questions = listOf(
        Question("What is the capital of France?", listOf("Berlin", "Paris", "Madrid", "Rome"), 1),
        Question("What is 2 + 2?", listOf("3", "4", "5", "6"), 1),
        Question("Which planet is known as the Red Planet?", listOf("Earth", "Venus", "Mars", "Jupiter"), 2),
        Question("What is the boiling point of water?", listOf("90°C", "100°C", "110°C", "120°C"), 1),
        Question("Who wrote 'Hamlet'?", listOf("Chaucer", "Shakespeare", "Milton", "Keats"), 1),
        Question("Which gas do plants absorb?", listOf("Oxygen", "Carbon Dioxide", "Hydrogen", "Nitrogen"), 1),
        Question("What is the largest mammal?", listOf("Elephant", "Blue Whale", "Giraffe", "Hippo"), 1),
        Question("Which country has the largest population?", listOf("USA", "China", "India", "Russia"), 2),
        Question("What is H2O?", listOf("Salt", "Hydrogen", "Water", "Oxygen"), 2),
        Question("Which is the smallest continent?", listOf("Australia", "Europe", "Antarctica", "South America"), 0),
        Question("Which organ pumps blood?", listOf("Brain", "Liver", "Heart", "Lung"), 2),
        Question("What color is the sky on a clear day?", listOf("Red", "Blue", "Green", "Yellow"), 1),
        Question("How many legs does a spider have?", listOf("6", "8", "10", "12"), 1)
    )

    private var currentQuestionIndex = 0
    private var score = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        super is used to call a method from the parent class
        setContentView(R.layout.activity_main)
//        "Show the screen layout from the file named activity_main.xml.
//This is a special function called onCreate.
//
//It runs when your app screen (activity) starts.
//
//savedInstanceState is used to restore previous data if the app was paused or rotated

        questionTextView = findViewById(R.id.questionTextView)
        feedbackTextView = findViewById(R.id.feedbackTextView)
        nextButton = findViewById(R.id.nextButton)
        trackScoreButton = findViewById(R.id.trackScoreButton)

        optionButtons = listOf(
            findViewById(R.id.optionButton1),
            findViewById(R.id.optionButton2),
            findViewById(R.id.optionButton3),
            findViewById(R.id.optionButton4)
        )

        loadQuestion()

        optionButtons.forEachIndexed { index, button ->
            button.setOnClickListener {
                checkAnswer(index)
            }
        }

        nextButton.setOnClickListener {
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
                loadQuestion()
            } else {
                feedbackTextView.text = "🎉 Quiz Completed! 🎉\nYour Score: $score / ${questions.size}"
                questionTextView.text = "Great job!"
                optionButtons.forEach { it.isEnabled = false }
                nextButton.isEnabled = false
                trackScoreButton.isEnabled = false
            }
        }

        trackScoreButton.setOnClickListener {
            feedbackTextView.text = "📊 Score: $score / ${questions.size}"
        }
    }

    private fun loadQuestion() {
        val question = questions[currentQuestionIndex]
        questionTextView.text = question.question
        feedbackTextView.text = ""
        optionButtons.forEachIndexed { index, button ->
            button.text = question.options[index]
            button.setBackgroundColor(ContextCompat.getColor(this, R.color.teal_200))
            button.isEnabled = true
        }
    }

    private fun checkAnswer(selectedIndex: Int) {
        val correctIndex = questions[currentQuestionIndex].correctAnswerIndex
        if (selectedIndex == correctIndex) {
            feedbackTextView.text = "✅ Correct!"
            optionButtons[selectedIndex].setBackgroundColor(ContextCompat.getColor(this, R.color.correct_green))
            score++
        } else {
            feedbackTextView.text = "❌ Wrong!"
            optionButtons[selectedIndex].setBackgroundColor(ContextCompat.getColor(this, R.color.wrong_red))
            optionButtons[correctIndex].setBackgroundColor(ContextCompat.getColor(this, R.color.correct_green))
        }
        optionButtons.forEach { it.isEnabled = false }
    }
}
