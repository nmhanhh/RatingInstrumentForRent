package com.example.ratinginstrumentforrent

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    data class Instrument(
        val name: String,
        val imageRes: Int,
        val rating: Double,
        val price: Int
    )

    private val instruments = listOf(
        Instrument("Yamaha F400 Acoustic Guitar", R.drawable.aguitar, 4.5, 200),
        Instrument("Yamaha EG112GPII Electric Guitar", R.drawable.eguitar, 4.8, 200),
        Instrument("Yamaha TRBX505 Bass Guitar", R.drawable.bass, 4.3, 500),
        Instrument("Yamaha MODX8+ Synthesizer", R.drawable.synth, 4.7, 1900)
    )

    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        val imgInstrument = findViewById<ImageView>(R.id.imgInstrument)
        val txtInstrumentName = findViewById<TextView>(R.id.txtInstrumentName)
        val txtRating = findViewById<TextView>(R.id.txtRating)
        val txtPrice = findViewById<TextView>(R.id.txtPrice)
        val chkCase = findViewById<CheckBox>(R.id.chkCase)
        val chkAmp = findViewById<CheckBox>(R.id.chkAmp)
        val chkStand = findViewById<CheckBox>(R.id.chkStand)
        val chkPedal = findViewById<CheckBox>(R.id.chkPedal)
        val btnPrev = findViewById<TextView>(R.id.btnPrev)
        val btnNext = findViewById<TextView>(R.id.btnNext)
        val btnBorrow = findViewById<Button>(R.id.btnBorrow)

        fun updateInstrument() {
            val current = instruments[currentIndex]
            imgInstrument.setImageResource(current.imageRes)
            txtInstrumentName.text = current.name
            txtRating.text = current.rating.toString()
            txtPrice.text = "C${current.price} / month"

            // Reset all checkboxes
            chkCase.isChecked = false
            chkAmp.isChecked = false
            chkStand.isChecked = false
            chkPedal.isChecked = false

            // Hide all by default
            chkCase.visibility = CheckBox.GONE
            chkAmp.visibility = CheckBox.GONE
            chkStand.visibility = CheckBox.GONE
            chkPedal.visibility = CheckBox.GONE

            val name = current.name.lowercase()

            when {
                "acoustic guitar" in name -> {
                    chkCase.visibility = CheckBox.VISIBLE
                    chkStand.visibility = CheckBox.VISIBLE
                }

                "electric guitar" in name -> {
                    chkCase.visibility = CheckBox.VISIBLE
                    chkAmp.visibility = CheckBox.VISIBLE
                    chkPedal.visibility = CheckBox.VISIBLE
                }

                "bass guitar" in name -> {
                    chkCase.visibility = CheckBox.VISIBLE
                    chkAmp.visibility = CheckBox.VISIBLE
                    chkStand.visibility = CheckBox.VISIBLE
                }

                "synthesizer" in name -> {
                    chkCase.visibility = CheckBox.VISIBLE
                    chkStand.visibility = CheckBox.VISIBLE
                    chkPedal.visibility = CheckBox.VISIBLE
                }
            }
        }

        // Initial display
        updateInstrument()

        // Next/Previous navigation
        btnNext.setOnClickListener {
            currentIndex = (currentIndex + 1) % instruments.size
            updateInstrument()
        }

        btnPrev.setOnClickListener {
            currentIndex = if (currentIndex - 1 < 0) instruments.size - 1 else currentIndex - 1
            updateInstrument()
        }

        // Borrow button
        btnBorrow.setOnClickListener {
            val current = instruments[currentIndex]

            // Collect selected options from checkboxes
            val selectedOptions = listOfNotNull(
                if (chkCase.isChecked) "Case" else null,
                if (chkAmp.isChecked) "Amp" else null,
                if (chkStand.isChecked) "Stand" else null,
                if (chkPedal.isChecked) "Pedal" else null
            )
            val includedItemsText = if (selectedOptions.isEmpty()) "None" else selectedOptions.joinToString(", ")

            // Start Booking activity
            val intent = Intent(this, Booking::class.java)
            intent.putExtra("instrumentName", current.name)
            intent.putExtra("instrumentImage", current.imageRes)
            intent.putExtra("includedItems", includedItemsText) // pass selected options
            startActivity(intent)
        }
    }
}