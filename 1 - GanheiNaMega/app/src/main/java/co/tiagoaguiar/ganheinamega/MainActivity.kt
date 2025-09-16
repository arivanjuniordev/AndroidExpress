package co.tiagoaguiar.ganheinamega

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editNumber: EditText = findViewById(R.id.edit_number)
        val txtResult: TextView = findViewById(R.id.text_result)
        val btnGenerate: Button = findViewById(R.id.button)

        prefs = getSharedPreferences("db", MODE_PRIVATE)
        val result = prefs.getString("result", null)

        result?.let {
            txtResult.text = "Última aposta: $it"
        }

        btnGenerate.setOnClickListener {
            val text = editNumber.text.toString()
            numberGenerate(text, txtResult)
        }
    }

    private fun numberGenerate(text: String, txtResult: TextView) {
        if (text.isEmpty()) {
            Toast.makeText(this, "Informe um número entre 6 e 15", Toast.LENGTH_LONG).show()
            return
        }

        val qtd = text.toInt()

        if (qtd < 6 || qtd > 15) {
            Toast.makeText(this, "Informe um número entre 6 e 15", Toast.LENGTH_LONG).show()
            return
        }

        val numbers = mutableSetOf<Int>()

        while (true) {
            val number = Random.nextInt(60)
            numbers.add(number + 1)
            if (numbers.size == qtd) {
                break
            }
        }
        txtResult.text = numbers.joinToString(" - ")

        prefs.edit().apply{
            putString("result", txtResult.text.toString())
            apply()
        }
    }
}

