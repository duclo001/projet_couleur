package com.example.ua2cour1projet2

import android.graphics.Color
import android.os.Bundle
import android.os.PersistableBundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar



import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var menuObjet: Menu
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)


    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_option, menu)
            return super.onCreateOptionsMenu(menu)

    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        val main = findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.main)
        super.onOptionsItemSelected(item)




       item.setChecked(true)


        when (item.itemId) {
            R.id.item1 -> main.setBackgroundColor(Color.RED)
            R.id.item2 -> main.setBackgroundColor(Color.GREEN)
            R.id.item3 -> main.setBackgroundColor(Color.BLUE)
        }
        return super.onOptionsItemSelected(item)
    }
}






