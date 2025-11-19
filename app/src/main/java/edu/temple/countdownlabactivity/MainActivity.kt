package edu.temple.countdownlabactivity

import android.R.attr.button
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat.enableEdgeToEdge
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private val TAG = "MAIN"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.action_menu, menu)
        return super.onCreateOptionsMenu(menu)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.secondsInput -> {
                inputSeconds()
                true
            }
            R.id.button  -> {
                startButton()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun startButton() {
        val button = findViewById<Button>(R.id.button)

        button.setOnClickListener { }
    }

    private fun inputSeconds() {

        val input = findViewById<EditText>(R.id.secondsInput)
        val text = input.text?.toString()?.trim()
        val seconds = text?.toIntOrNull()

        if (seconds == null || seconds < 0) {
            Log.w(TAG, "Invalid seconds: $text")
            input.error = "Enter a non-negative integer"
            return@inputSeconds
        }

        val intent = Intent(this, CountdownService::class.java)
            .putExtra(CountdownService.EXTRA_SECONDS, seconds)
        startService(intent)
    }
}