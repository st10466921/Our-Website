package vcmsa.ci.mymultiplicationapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.EditText
import android.widget.TextView
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val edtNumberInput = findViewById<EditText>(R.id.edtNumberInput)
        val txtResults = findViewById<TextView>(R.id.txtResults)
        val btnGenerate = findViewById<Button>(R.id.btnGenerate)
        val btnReset = findViewById<Button>(R.id.btnReset)


        btnGenerate.setOnClickListener{
            val numberText = edtNumberInput.text.toString()
            if (numberText.isNotEmpty()) {
                val number = numberText.toInt()
                val result = StringBuilder() //used StringBuilder to build long string efficiently
                for (r in 1..10) {
                    result.append("$number * $r = ${number * r}\n")
                }
                txtResults.text = result.toString()
            }else {
                txtResults.text = "Enter a valid number"
            }
        }
        btnReset.setOnClickListener{
            txtResults.text = ""
            edtNumberInput.setText("")
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}