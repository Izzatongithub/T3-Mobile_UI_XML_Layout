package com.example.formidentitasmahasiswa

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val etNamaLengkap = findViewById<EditText>(R.id.etNamaLengkap)

        val cbHobiSatu = findViewById<CheckBox>(R.id.cbHobiSatu)
        val cbHobiDua = findViewById<CheckBox>(R.id.cbHobiDua)
        val cbHobiTiga = findViewById<CheckBox>(R.id.cbHobiTiga)

        val rgJenisKelamin = findViewById<RadioGroup>(R.id.rgJenisKelamin)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnSubmit.setOnClickListener {

            //ambil nilai dari form
            val namaLengkap = etNamaLengkap.text.toString().trim()

            val selectedHobi = mutableListOf<String>()
            if (cbHobiSatu.isChecked) selectedHobi.add("Mancing")
            if (cbHobiDua.isChecked) selectedHobi.add("Running")
            if (cbHobiTiga.isChecked) selectedHobi.add("Renang")

            if (namaLengkap.isEmpty()){
                etNamaLengkap.error = "Nama tidak boleh kosong!"
                etNamaLengkap.requestFocus()
                return@setOnClickListener
            }

            //validasi gender
            val selectedJenisKelamin = rgJenisKelamin.checkedRadioButtonId
            val jenisKelamin = when (selectedJenisKelamin){
                R.id.rbLaki -> "Laki-laki"
                R.id.rbPerempuan -> "Perempuan"
                else -> ""
            }

            if (jenisKelamin.isEmpty()){
                Toast.makeText(this, "Pilih jenis kelamin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            //hasil input form
            tvHasil.text =
                    "Nama           \t\t\t\t: $namaLengkap\n" +
                    "Jenis Kelamin  \t: $jenisKelamin\n" +
                    "Hobi           \t\t\t\t\t: ${selectedHobi.joinToString(", ")}"
        }
    }
}