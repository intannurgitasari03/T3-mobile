package com.example.t3_mobile

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val inputNama = findViewById<EditText>(R.id.inputNama)
        val jenisKelamin = findViewById<RadioGroup>(R.id.jenisKelamin)
        val hobiMembaca = findViewById<CheckBox>(R.id.hobiMembaca)
        val hobiCoding = findViewById<CheckBox>(R.id.hobiCoding)
        val hobiOlahraga = findViewById<CheckBox>(R.id.hobiOlahraga)
        val tmpHasil = findViewById<Button>(R.id.tmpHasil)
        val hasil = findViewById<TextView>(R.id.hasil)

        tmpHasil.setOnClickListener {
            val nama = inputNama.text.toString().trim()
            val genderId = jenisKelamin.checkedRadioButtonId

            inputNama.isActivated = false

            if (nama.isEmpty()) {
                inputNama.isActivated = true
                inputNama.error = "Nama wajib diisi!"
                Toast.makeText(this, "Nama tidak boleh kosong!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (genderId == -1) {
                Toast.makeText(this, "Silakan pilih jenis kelamin terlebih dahulu", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val rbTerpilih = findViewById<RadioButton>(genderId)
            val kelamin = rbTerpilih.text.toString()

            val hobiList = mutableListOf<String>()
            if (hobiMembaca.isChecked) hobiList.add("Membaca")
            if (hobiCoding.isChecked) hobiList.add("Coding")
            if (hobiOlahraga.isChecked) hobiList.add("Olahraga")

            val hobiText = if (hobiList.isNotEmpty()) hobiList.joinToString(", ") else "-"

            hasil.text = """
                HASIL INPUT:
                Nama    : $nama
                Kelamin : $kelamin
                Hobi    : $hobiText
            """.trimIndent()
            inputNama.error = null
        }
    }
}