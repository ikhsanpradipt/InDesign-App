package com.instudio.moproject

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val nama = intent.getStringExtra("nama") ?: "User"
        findViewById<TextView>(R.id.tvWelcome).text = "Welcome, $nama"

        // Katalog layanan
        findViewById<ImageButton>(R.id.btnLogo).setOnClickListener {
            startActivity(Intent(this, LogoActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnPoster).setOnClickListener {
            startActivity(Intent(this, PosterActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnKaos).setOnClickListener {
            startActivity(Intent(this, KaosActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnJersey).setOnClickListener {
            startActivity(Intent(this, JerseyActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnBanner).setOnClickListener {
            startActivity(Intent(this, BannerActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnPesanSekarang).setOnClickListener {
            startActivity(Intent(this, OrderActivity::class.java))
        }

        findViewById<ImageButton>(R.id.btnTentangKami).setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
        }

        // Bottom Navigation
        findViewById<LinearLayout>(R.id.navOrder).setOnClickListener {
            startActivity(Intent(this, PesananActivity::class.java))
            finish()
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
            finish()
        }

        findViewById<LinearLayout>(R.id.navSettings).setOnClickListener {
            startActivity(Intent(this, SettingsActivity::class.java))
            finish()
        }
    }
}