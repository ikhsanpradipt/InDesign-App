package com.instudio.moproject

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val logoSection = findViewById<LinearLayout>(R.id.logoSection)
        val etNama = findViewById<EditText>(R.id.etNama)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)

        val anim = AnimationUtils.loadAnimation(this, R.anim.fade_up)

        logoSection.startAnimation(anim)

        etNama.postDelayed({
            etNama.startAnimation(anim)
        }, 200)

        btnMasuk.postDelayed({
            btnMasuk.startAnimation(anim)
        }, 400)

        btnMasuk.setOnClickListener {
            val nama = etNama.text.toString()
            val intent = Intent(this, DashboardActivity::class.java)
            intent.putExtra("nama", nama)
            startActivity(intent)
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
        }
    }
}