package ro.pub.cs.systems.eim.practicaltest01

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.provider.SyncStateContract
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.lang.Double.sum

class PracticalTest01 : AppCompatActivity() {
    private lateinit var navigateButton: Button
    private lateinit var pressMeButton: Button
    private lateinit var pressMeButtonToo: Button
    private lateinit var text1: TextView
    private lateinit var text2: TextView

    private lateinit var receiver: PracticalTest01Receiver

    companion object {
        private const val SECUNDARY_ACTIVITY_REQUEST_CODE = 1
    }

    fun gestionareService(view: View) {


        val num1 = findViewById<TextView>(R.id.text1).text.toString().toIntOrNull() ?: 0
        val num2 = findViewById<TextView>(R.id.text2).text.toString().toIntOrNull() ?: 0
        val sum = num1 + num2


        if (sum > 10) {
            val intent = Intent(this, PracticalTest01Service::class.java).apply {
                putExtra("num1", num1)
                putExtra("num2", num2)
            }
            startService(intent)

        } else {
            stopService(Intent(this, PracticalTest01Service::class.java))

        }
    }

    private val incrementButtonListener = View.OnClickListener { view ->
        when (view?.id) {
            R.id.button1 -> {text1.text = (text1.text.toString().toInt() + 1).toString()
            gestionareService(view)}
            R.id.button2 -> {text2.text = (text2.text.toString().toInt() + 1).toString()
            gestionareService(view)}
            R.id.navigateButton -> {
                val result = text1.text.toString().toInt() + text2.text.toString().toInt()
                val intent = Intent(this, PracticalTest01SecondaryActivity::class.java)
                intent.putExtra("result", result)
                startActivityForResult(intent, SECUNDARY_ACTIVITY_REQUEST_CODE)
            }
        }
    }

    override fun onSaveInstanceState(savedInstanceState: Bundle) {
        super.onSaveInstanceState(savedInstanceState)
        savedInstanceState.putString("text1", text1.text.toString())
        savedInstanceState.putString("text2", text2.text.toString())
    }

    override fun onRestoreInstanceState(savedInstanceState: Bundle) {
        super.onRestoreInstanceState(savedInstanceState)

        savedInstanceState.getString("text1")?.let { text1.text = it }
        savedInstanceState.getString("text2")?.let { text2.text = it }

    }

    override fun onResume() {
        super.onResume()
        receiver = PracticalTest01Receiver()
        val filter = android.content.IntentFilter().apply {
            addAction(Constants.ACTION_1)
            addAction(Constants.ACTION_2)
            addAction(Constants.ACTION_3)
        }
        registerReceiver(receiver, filter,  Context.RECEIVER_NOT_EXPORTED)
    }

    override fun onPause() {
        unregisterReceiver(receiver)
        super.onPause()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_practical_test01)
        navigateButton = findViewById(R.id.navigateButton)
        pressMeButton = findViewById(R.id.button1)
        pressMeButtonToo = findViewById(R.id.button2)
        text1 = findViewById(R.id.text1)
        text2 = findViewById(R.id.text2)
        pressMeButton.setOnClickListener(incrementButtonListener)
        pressMeButtonToo.setOnClickListener(incrementButtonListener)
        navigateButton.setOnClickListener(incrementButtonListener)


    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, intent: Intent?) {
        if (requestCode == SECUNDARY_ACTIVITY_REQUEST_CODE) {
            Toast.makeText(this, "The activity returned with result " + resultCode,
                            Toast.LENGTH_LONG).show()
        } else {
            super.onActivityResult(requestCode, resultCode, intent)
        }
    }

    override fun onDestroy() {
        stopService(Intent(this, PracticalTest01Service::class.java))
        super.onDestroy()
    }
}