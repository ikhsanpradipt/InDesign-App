package com.instudio.moproject

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val etNama = findViewById<EditText>(R.id.etNama)
        val spinnerLayanan = findViewById<Spinner>(R.id.spinnerLayanan)
        val spinnerPaket = findViewById<Spinner>(R.id.spinnerPaket)
        val etCatatan = findViewById<EditText>(R.id.etCatatan)
        val btnKirim = findViewById<Button>(R.id.btnKirim)

        val layananList = arrayOf("Desain Logo", "Desain Poster", "Desain Kaos", "Desain Jersey", "Desain Banner")
        val paketList = arrayOf("Basic", "Standard", "Premium")

        spinnerLayanan.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, layananList)
        spinnerPaket.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, paketList)

        btnKirim.setOnClickListener {
            val nama = etNama.text.toString()
            val layanan = spinnerLayanan.selectedItem.toString()
            val paket = spinnerPaket.selectedItem.toString()
            val catatan = etCatatan.text.toString()

            val intent = Intent(this, OrderSuccessActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("layanan", layanan)
            intent.putExtra("paket", paket)
            intent.putExtra("catatan", catatan)
            startActivity(intent)
        }
    }
}