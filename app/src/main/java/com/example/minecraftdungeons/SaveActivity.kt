package com.example.minecraftdungeons

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SaveActivity : AppCompatActivity() {
    private lateinit var syncBtn: Button
    private lateinit var statusTxt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_save)

        syncBtn = findViewById(R.id.btnSync)
        statusTxt = findViewById(R.id.txtStatus)

        syncBtn.setOnClickListener {
            // TODO: implement cloud sync using Firebase Firestore or custom server
            statusTxt.text = "Syncing save..."
        }
    }
}