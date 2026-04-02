package com.timothy.simba_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        Healthy recipe intent
//        finding the views from the layout using their  IDs
//        create a variable to store the buttons
        val recipe=findViewById<Button> (R.id.recipes)

//        set on click listener

        recipe.setOnClickListener {
//            write your intents
            val recipeIntent= Intent(applicationContext, HealthRecipies::class.java)
            startActivity(recipeIntent)

        }
//        NUTRITION INTENT
        val nitrition=findViewById<Button>(R.id.nutrition)

//        set on clik listener
        nitrition.setOnClickListener {

            val nitrition= Intent(applicationContext, NitritionAdvice::class.java)
            startActivity(nitrition)
        }
//        Meditation intent
        val meditation=findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val meditation= Intent(applicationContext, Meditation::class.java)
            startActivity(meditation)
        }
    }
}