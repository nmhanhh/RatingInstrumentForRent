package com.example.ratinginstrumentforrent

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class Success : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        // Views
        val txtSuccessMessage = findViewById<TextView>(R.id.txtSuccessMessage)
        val imgSuccessInstrument = findViewById<ImageView>(R.id.imgSuccessInstrument)
        val txtInstrumentName = findViewById<TextView>(R.id.txtInstrumentNameSuccess)
        val txtIncluded = findViewById<TextView>(R.id.txtIncluded)
        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val txtRatingResult = findViewById<TextView>(R.id.txtRatingResult)
        val btnReturnHome = findViewById<Button>(R.id.btnReturnHome)

        // Retrieve data passed from Booking
        val instrumentName = intent.getStringExtra("instrumentName") ?: "Instrument"
        val instrumentImage = intent.getIntExtra("instrumentImage", R.drawable.aguitar)
        val includedItems = intent.getStringExtra("includedItems") ?: "None"

        // Set data
        txtSuccessMessage.text = "You booked $instrumentName successfully!"
        imgSuccessInstrument.setImageResource(instrumentImage)
        txtInstrumentName.text = instrumentName
        txtIncluded.text = "Included: $includedItems"

        // Rating listener
        ratingBar.setOnRatingBarChangeListener { _, rating, _ ->
            txtRatingResult.text = "You gave us ${rating.toInt()}"
        }

        // Return to Home / Book More button
        btnReturnHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // Clear the back stack so user can't go back to Success page
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}