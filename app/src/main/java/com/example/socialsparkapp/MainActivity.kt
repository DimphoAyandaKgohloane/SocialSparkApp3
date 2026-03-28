package com.example.socialsparkapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    lateinit var etTimeInput: EditText
    lateinit var tvSuggestion: TextView
    lateinit var btnGetSpark: Button
    lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etTimeInput = findViewById(R.id.etTimeInput)
        tvSuggestion = findViewById(R.id.tvSuggestion)
        btnGetSpark = findViewById(R.id.btnGetSpark)
        btnReset = findViewById(R.id.btnReset)

        btnGetSpark.setOnClickListener {
            val time = etTimeInput.text.toString()

            if (time == "morning") {
                tvSuggestion.text = "Send a good morning text to a family member"

            } else if (time == "mid-morning") {
                tvSuggestion.text = "Reach ot to a colleague with a quick thank you"

            } else if (time == "afternoon") {
                tvSuggestion.text = "Share a funny meme with a friend"

            } else if (time == "snack-time") {
                tvSuggestion.text = "Send a quick thinking of you message"

            } else if (time == "dinner") {
                tvSuggestion.text = "Call a friend for a 5-minute catch-up"

            } else if (time == "night") {
                tvSuggestion.text = "Leave a thoughtful comment on a friends post"

            } else if (time == "") {
                tvSuggestion.text = "Please enter a time of day to get your spark"

            } else {
                tvSuggestion.text = "Invalid input. Try: morning, mid-morning, afternoon, dinner or night"

            }
        }

        btnReset.setOnClickListener {
            etTimeInput.text.clear()
            tvSuggestion.text = ""
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}