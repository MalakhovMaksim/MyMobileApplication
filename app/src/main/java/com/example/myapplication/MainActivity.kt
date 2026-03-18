package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val startSessionButton: Button = findViewById(R.id.start_session_button)
        val viewResourcesButton: Button = findViewById(R.id.view_resources_button)
        val viewQuotesButton: Button = findViewById(R.id.view_quotes_button)
        val viewCalendarButton: Button = findViewById(R.id.view_calendar_button)

        startSessionButton.setOnClickListener {
            val intent = Intent(this, SessionActivity::class.java)
            startActivity(intent)
        }

        viewResourcesButton.setOnClickListener {
            val intent = Intent(this, ResourcesActivity::class.java)
            startActivity(intent)
        }

        viewQuotesButton.setOnClickListener {
            val intent = Intent(this, QuotesActivity::class.java)
            startActivity(intent)
        }

        viewCalendarButton.setOnClickListener {
            val intent = Intent(this, CalendarActivity::class.java)
            startActivity(intent)
        }

        val randomQuoteTextView: TextView = findViewById(R.id.random_quote_text_view)
        randomQuoteTextView.text = getRandomQuote()
    }

    private fun getRandomQuote(): String {
        val quotes = listOf(
            "The greatest glory in living lies not in never falling, but in rising every time we fall. - Nelson Mandela",
            "The way to get started is to quit talking and begin doing. - Walt Disney",
            "Your time is limited, don't waste it living someone else's life. - Steve Jobs",
            "If life were predictable it would cease to be life, and be without flavor. - Eleanor Roosevelt"
        )
        return quotes.random()
    }
}