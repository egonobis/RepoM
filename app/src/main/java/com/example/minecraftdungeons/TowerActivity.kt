package com.example.minecraftdungeons

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TowerActivity : AppCompatActivity() {
    private lateinit var completeBtn: Button
    private lateinit var statusTxt: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tower)

        completeBtn = findViewById(R.id.btnComplete)
        statusTxt = findViewById(R.id.txtStatus)

        completeBtn.setOnClickListener {
            // TODO: mark weekly tower challenge as completed and sync
            statusTxt.text = "Tower challenge completed!"
        }
    }
}