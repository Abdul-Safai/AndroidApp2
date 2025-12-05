package com.trios2025dej.androidapp2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.trios2025dej.androidapp2.data.CartStore

class PaymentActivity : AppCompatActivity() {

    private lateinit var txtPaymentTotal: TextView
    private lateinit var edtCardName: EditText
    private lateinit var edtCardNumber: EditText
    private lateinit var edtExpiry: EditText
    private lateinit var edtCvv: EditText
    private lateinit var btnConfirmPayment: Button
    private lateinit var btnBackToCart: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        txtPaymentTotal = findViewById(R.id.txtPaymentTotal)
        edtCardName = findViewById(R.id.edtCardName)
        edtCardNumber = findViewById(R.id.edtCardNumber)
        edtExpiry = findViewById(R.id.edtExpiry)
        edtCvv = findViewById(R.id.edtCvv)
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment)
        btnBackToCart = findViewById(R.id.btnBackToCart)

        val totalFromCart = intent.getStringExtra("cart_total") ?: "Total: $0.00"
        txtPaymentTotal.text = totalFromCart

        btnConfirmPayment.setOnClickListener {
            if (!isFormValid()) {
                Toast.makeText(this, "Please fill in all payment fields.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            Toast.makeText(this, "Payment successful! Thank you.", Toast.LENGTH_LONG).show()

            CartStore.clear()
            finish()  // back to Cart / Main
        }

        btnBackToCart.setOnClickListener {
            finish() // just close and go back to CartActivity
        }
    }

    private fun isFormValid(): Boolean {
        val name = edtCardName.text.toString().trim()
        val number = edtCardNumber.text.toString().trim()
        val expiry = edtExpiry.text.toString().trim()
        val cvv = edtCvv.text.toString().trim()

        if (name.isEmpty() || number.isEmpty() || expiry.isEmpty() || cvv.isEmpty()) return false
        if (number.length < 12) return false
        if (cvv.length < 3) return false

        return true
    }
}
