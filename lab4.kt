package com.example.lab4

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val startForResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->

            if (result.resultCode == Activity.RESULT_OK) {
                result.data?.let { data ->
                    val drink = data.getStringExtra("drink")
                    val sugar = data.getStringExtra("sugar")
                    val ice = data.getStringExtra("ice")

                    findViewById<TextView>(R.id.tvMeal).text =
                        "飲料：$drink\n\n甜度：$sugar\n\n冰塊：$ice"
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnChoice).setOnClickListener {
            startForResult.launch(Intent(this, SecActivity::class.java))
        }
    }
}
