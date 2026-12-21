package com.example.fitnessclub

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FormulaireActivity : AppCompatActivity() {

    private val prix = intArrayOf(150, 200, 300, 100)
    private var mois = 1

    private lateinit var spinner: Spinner
    private lateinit var cbCoaching: CheckBox
    private lateinit var cbCours: CheckBox
    private lateinit var tvMois: TextView
    private lateinit var tvTotal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_formulaire)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etNom = findViewById<EditText>(R.id.etNom)
        val etTelephone = findViewById<EditText>(R.id.etTelephone)
        spinner = findViewById(R.id.spinnerAbonnement)
        val rbMatin = findViewById<RadioButton>(R.id.rbMatin)
        cbCoaching = findViewById(R.id.cbCoaching)
        cbCours = findViewById(R.id.cbCours)
        tvMois = findViewById(R.id.tvMois)
        tvTotal = findViewById(R.id.tvTotal)
        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMoins = findViewById<Button>(R.id.btnMoins)
        val btnValider = findViewById<Button>(R.id.btnValider)

        // Mise à jour du total à chaque changement
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(p: AdapterView<*>?, v: View?, pos: Int, id: Long) {
                calculer()
            }
            override fun onNothingSelected(p: AdapterView<*>?) {}
        }
        findViewById<android.widget.RadioGroup>(R.id.rgCreneau)
            .setOnCheckedChangeListener { _, _ -> calculer() }
        cbCoaching.setOnCheckedChangeListener { _, _ -> calculer() }
        cbCours.setOnCheckedChangeListener { _, _ -> calculer() }

        btnPlus.setOnClickListener {
            mois++
            calculer()
        }

        btnMoins.setOnClickListener {
            if (mois > 1) {
                mois--
                calculer()
            } else {
                Toast.makeText(this, "Minimum : 1 mois", Toast.LENGTH_SHORT).show()
            }
        }

        // Clic long : remet le nombre de mois à 1
        tvMois.setOnLongClickListener {
            mois = 1
            calculer()
            true
        }

        btnValider.setOnClickListener {
            val nom = etNom.text.toString().trim()
            val tel = etTelephone.text.toString().trim()

            if (nom.isEmpty() || tel.isEmpty()) {
                Toast.makeText(this, "Nom et téléphone obligatoires", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val options = mutableListOf<String>()
            if (cbCoaching.isChecked) options.add("Coaching")
            if (cbCours.isChecked) options.add("Cours collectif")
            val optionTexte = if (options.isEmpty()) "Aucune" else options.joinToString(", ")

            AlertDialog.Builder(this)
                .setTitle("Confirmation")
                .setMessage("Confirmer l'inscription de $nom ?")
                .setNegativeButton("Annuler", null)
                .setPositiveButton("Confirmer") { _, _ ->
                    val intent = Intent(this, RecapitulatifActivity::class.java)
                    intent.putExtra("nom", nom)
                    intent.putExtra("telephone", tel)
                    intent.putExtra("abonnement", spinner.selectedItem.toString())
                    intent.putExtra("creneau", if (rbMatin.isChecked) "Matin" else "Soir")
                    intent.putExtra("option", optionTexte)
                    intent.putExtra("mois", mois)
                    intent.putExtra("total", total())
                    startActivity(intent)
                }
                .show()
        }

        calculer()
    }

    private fun total(): Int {
        var mensuel = prix[spinner.selectedItemPosition]
        if (cbCoaching.isChecked) mensuel += 50
        if (cbCours.isChecked) mensuel += 30
        return mensuel * mois
    }

    private fun calculer() {
        tvMois.text = mois.toString()
        tvTotal.text = "Total : ${total()} DH"
    }
}