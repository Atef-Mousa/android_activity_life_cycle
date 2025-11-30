package com.atefmousa.activity_life_cycle

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        returnData()
        val buttonSave = findViewById<Button>(R.id.button_save)
        buttonSave.setOnClickListener {
            saveData()
        }
        val button = findViewById<Button>(R.id.button_1)
        button.setOnClickListener {
            val intent = Intent(this, InfoActivity::class.java)
//            finish()
            startActivity(intent)
        }
        Toast.makeText(this, "We created Activity", Toast.LENGTH_SHORT).show()

    }

    private fun returnData() {
        val sharedPref = getPreferences(Context.MODE_PRIVATE)
        val savedData = sharedPref.getString("data", null)
        if (savedData != null) {
            val textView: TextView = findViewById(R.id.saved_data)
            textView.text = savedData
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "OnStart")
        Toast.makeText(this, "We started Activity", Toast.LENGTH_SHORT).show()

    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "onResume")
        Toast.makeText(this, "We resumed Activity", Toast.LENGTH_SHORT).show()
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "ONPause")
        Toast.makeText(this, "We paused Activity", Toast.LENGTH_SHORT).show()
    }

    override fun onStop() {
        Log.d("LIFECYCLE", "OnStop")
        super.onStop()
        Toast.makeText(this, "We stopped Activity", Toast.LENGTH_SHORT).show()

    }

    override fun onDestroy() {
        super.onDestroy()
        Toast.makeText(this, "We destroyed Activity", Toast.LENGTH_SHORT).show()
    }
    override fun onRestart() {
        super.onRestart()
        Toast.makeText(this, "we restarted Activity", Toast.LENGTH_SHORT).show()
    }

}

private fun MainActivity.saveData() {
    val sharedPref = getPreferences(Context.MODE_PRIVATE)
    val editor = sharedPref.edit()
    val editText: EditText = findViewById(R.id.edit_text)
    val data = editText.text.toString()
    editor.putString("data",data )
    editor.apply()
    val savedData = sharedPref.getString("data", null)
    if (savedData != null) {
        val textView: TextView = findViewById(R.id.saved_data)
        textView.text = savedData
    }
}
