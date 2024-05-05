package com.example.pass_task2a_wish_you_were_here

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        // sets layout activity_main

        val intent = Intent(this, DetailsActivity::class.java)
        /* creates intent object which the intent variable holds reference to. 'this' in intent
        refers to this activity instance, and DetailsActivity is the target of the intent */

        val ivChadstone = findViewById<ImageView>(R.id.ivChadstone)
        // storing a reference to ImageView ivChadstone in variable ivChadstone

        val ivMelbourne = findViewById<ImageView>(R.id.ivMelbourne)
        // storing a reference to ImageView ivMelbourne in variable ivMelbourne

        val ivWaverly = findViewById<ImageView>(R.id.ivWaverlyGardens)
        // storing a reference to ImageView ivWaverlyGardens in variable ivWaverly

        val ivWestfield = findViewById<ImageView>(R.id.ivWestfield)
        // storing a reference to ImageView ivWestfield in variable ivWestfield

        val chadstone = Information("Chadstone", "Malvern East", "20/04/2024", 5f)
        /* creates instance of data class Information and variable chadstone holds reference to it.
        Then arguments are passed that represent properties specified in the data class. Same goes for the rest
        below. The f for the rating attribute is to specify it is a float otherwise the rating bar won't have its value set
        as it expects a float */

        val melbourneCentral = Information("Melbourne Central", "Melbourne", "18/04/2024", 5f)
        val waverlyGardens = Information("Waverly Gardens", "Mulgrave", "14/04/2024", 3f)
        val westfieldFountainGate = Information("Fountain Gate", "Narre Warren", "16/04/2024", 4f)

        ivChadstone.setOnClickListener {
            intent.putExtra("info", chadstone)
            startActivity(intent)
        }

        ivMelbourne.setOnClickListener {
            intent.putExtra("info", melbourneCentral)
            startActivity(intent)
        }

        ivWaverly.setOnClickListener {
            intent.putExtra("info", waverlyGardens)
            startActivity(intent)
        }

        ivWestfield.setOnClickListener {
            intent.putExtra("info", westfieldFountainGate)
            startActivity(intent)
        }
        /* Each of the the above is a ClickListener for each ImageView. On the click of the specified ImageView
        the specified instance of the class Information will have its data put into the intent with the key info.
        The key is the same for all of them so that any of them are accessible in DetailsActivity with a single line.
        The activity specified as the target of the intent earlier is then started */

    }
}

