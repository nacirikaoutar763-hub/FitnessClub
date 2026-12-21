package com.example.fitnessclub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RecapitulatifActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recapitulatif)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<TextView>(R.id.tvAdherent).text =
            "Adhérent : ${intent.getStringExtra("nom")}"
        findViewById<TextView>(R.id.tvTelephone).text =
            "Téléphone : ${intent.getStringExtra("telephone")}"
        findViewById<TextView>(R.id.tvAbonnement).text =
            "Abonnement : ${intent.getStringExtra("abonnement")}"
        findViewById<TextView>(R.id.tvCreneau).text =
            "Créneau : ${intent.getStringExtra("creneau")}"
        findViewById<TextView>(R.id.tvOption).text =
            "Option : ${intent.getStringExtra("option")}"
        findViewById<TextView>(R.id.tvMois).text =
            "Mois : ${intent.getIntExtra("mois", 1)}"
        findViewById<TextView>(R.id.tvTotal).text =
            "Total : ${intent.getIntExtra("total", 0)} DH"

        findViewById<Button>(R.id.btnAccueil).setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
            startActivity(i)
        }
    }
}