package com.instudio.moproject

import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val btnBack = findViewById<ImageButton>(R.id.btnBack)
        val imgProfile = findViewById<ImageView>(R.id.imgProfile)
        val layoutIdentity = findViewById<LinearLayout>(R.id.layoutIdentity)
        val layoutContact = findViewById<LinearLayout>(R.id.layoutContact)

        btnBack.setOnClickListener {
            finish()
        }

        val anim = AnimationUtils.loadAnimation(this, R.anim.slide_up_fade)

        imgProfile.startAnimation(anim)

        layoutIdentity.postDelayed({
            layoutIdentity.startAnimation(anim)
        }, 200)

        layoutContact.postDelayed({
            layoutContact.startAnimation(anim)
        }, 400)
    }
}