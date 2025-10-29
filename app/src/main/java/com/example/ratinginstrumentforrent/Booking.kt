package com.example.ratinginstrumentforrent

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class Booking : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        // Match IDs from activity_details.xml
        val edtName = findViewById<EditText>(R.id.edtName)
        val edtMonths = findViewById<EditText>(R.id.edtMonths)
        val edtPhone = findViewById<EditText>(R.id.edtPhone)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)

        val txtErrorName = findViewById<TextView>(R.id.txtErrorName)
        val txtErrorEmail = findViewById<TextView>(R.id.txtErrorEmail)
        val txtErrorPhone = findViewById<TextView>(R.id.txtErrorPhone)
        val txtErrorMonths = findViewById<TextView>(R.id.txtErrorMonths)

        val btnCancel = findViewById<Button>(R.id.btnCancel)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val txtInstrumentNameBorrow = findViewById<TextView>(R.id.txtInstrumentNameBorrow)
        val imgInstrumentBorrow = findViewById<ImageView>(R.id.imgInstrumentBorrow)

        // Retrieve passed data from Intent
        val instrumentName = intent.getStringExtra("instrumentName") ?: "Instrument"
        val instrumentImage = intent.getIntExtra("instrumentImage", R.drawable.aguitar)

        txtInstrumentNameBorrow.text = instrumentName
        imgInstrumentBorrow.setImageResource(instrumentImage)

        btnCancel.setOnClickListener {
            finish() // Return to MainActivity
        }

        btnSave.setOnClickListener {
            val name = edtName.text.toString().trim()
            val months = edtMonths.text.toString().trim()
            val phone = edtPhone.text.toString().trim()
            val email = edtEmail.text.toString().trim()

            var valid = true

            // Hide all error messages first
            txtErrorName.visibility = TextView.GONE
            txtErrorEmail.visibility = TextView.GONE
            txtErrorPhone.visibility = TextView.GONE
            txtErrorMonths.visibility = TextView.GONE

            // Validation
            if (name.isEmpty() || name.length < 3) {
                txtErrorName.visibility = TextView.VISIBLE
                valid = false
            }

            if (months.isEmpty() || months.toIntOrNull() == null || months.toInt() <= 0) {
                txtErrorMonths.visibility = TextView.VISIBLE
                valid = false
            }

            if (phone.isEmpty() && email.isEmpty()) {
                txtErrorPhone.visibility = TextView.VISIBLE
                txtErrorEmail.visibility = TextView.VISIBLE
                valid = false
            } else {
                if (phone.isNotEmpty() && !phone.matches(Regex("^[0-9]{8,15}$"))) {
                    txtErrorPhone.visibility = TextView.VISIBLE
                    valid = false
                }
                if (email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    txtErrorEmail.visibility = TextView.VISIBLE
                    valid = false
                }
            }

            if (valid) {
                val includedItemsText = intent.getStringExtra("includedItems") ?: "None"

                val intent = Intent(this, Success::class.java)
                intent.putExtra("borrowerName", name)
                intent.putExtra("instrumentName", instrumentName)
                intent.putExtra("instrumentImage", instrumentImage)
                intent.putExtra("months", months)
                intent.putExtra("includedItems", includedItemsText) // pass user-selected options

                startActivity(intent)
                finish()
            }
        }
    }
}