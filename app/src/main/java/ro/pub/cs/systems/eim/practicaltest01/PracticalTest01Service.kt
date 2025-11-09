package ro.pub.cs.systems.eim.practicaltest01

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log

class PracticalTest01Service : Service() {

    override fun onBind(intent: Intent): IBinder {
        return TODO("Provide the return value")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {

        val num1 = intent?.getIntExtra("num1", 0) ?: 0
        val num2 = intent?.getIntExtra("num2", 0) ?: 0
        //Log.d("PracticalTest01Service", "onStartCommand() method was invoked")
        Thread {
            while (true) {
                val timestamp = System.currentTimeMillis()
                val mediaAritmetica = (num1 + num2) / 2
                val mediaGeometrica = Math.sqrt(num1.toDouble() * num2.toDouble())
                // aleg o actiune aleator
                val action = listOf(Constants.ACTION_1, Constants.ACTION_2, Constants.ACTION_3).random()

                val broadcastIntent = Intent().apply {
                    this.action = action
                    this.putExtra("timestamp", timestamp)
                    Log.d("PracticalTest01Service", "timestamp: $timestamp")
                    this.putExtra("mediaAritmetica", mediaAritmetica)
                    Log.d("PracticalTest01Service", "mediaAritmetica: $mediaAritmetica")
                    this.putExtra("mediaGeometrica", mediaGeometrica)
                    Log.d("PracticalTest01Service", "mediaGeometrica: $mediaGeometrica")
                }
                sendBroadcast(broadcastIntent)
                Thread.sleep(Constants.INTERVAL)
            }
        }.start()
        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
    }

}