package com.example.customapp

import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.tvStatus)
        val deviceText = findViewById<TextView>(R.id.tvDeviceInfo)
        val actionBtn = findViewById<Button>(R.id.btnAction)

        deviceText.text = "Dispositivo: ${Build.MANUFACTURER} ${Build.MODEL}\nAndroid: ${Build.VERSION.RELEASE} (SDK ${Build.VERSION.SDK_INT})"

        actionBtn.setOnClickListener {
            statusText.text = "Status: Serviço verificado com sucesso!"
        }
    }
}
