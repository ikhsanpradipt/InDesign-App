package com.instudio.moproject

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderSuccessActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_success)

        val nama = intent.getStringExtra("nama")
        val layanan = intent.getStringExtra("layanan")
        val paket = intent.getStringExtra("paket")

        val tvResult = findViewById<TextView>(R.id.tvResult)
        tvResult.text = "Pesanan berhasil dikirim!\n\nNama: $nama\nLayanan: $layanan\nPaket: $paket"
    }
}