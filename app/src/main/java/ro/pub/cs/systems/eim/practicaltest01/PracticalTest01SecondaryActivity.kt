package ro.pub.cs.systems.eim.practicaltest01

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PracticalTest01SecondaryActivity : AppCompatActivity() {
    private lateinit var okButton: Button
    private lateinit var cancelButton: Button
    private lateinit var textResult: TextView


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01_secondary)

        okButton = findViewById(R.id.okButton)
        cancelButton = findViewById(R.id.cancelButton)
        textResult = findViewById(R.id.textResult)

        val intent = intent
        if (intent != null) {
            val result = intent.getIntExtra("result", 0)
            textResult.text = result.toString()
        }
        okButton.setOnClickListener {
            setResult(RESULT_OK, null)
            finish()
        }
        cancelButton.setOnClickListener {
            setResult(RESULT_CANCELED, null)
            finish()
        }

    }
}