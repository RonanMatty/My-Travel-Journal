package com.example.pass_task2a_wish_you_were_here

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources

class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)
        // sets layout activity_details

        val opinion = resources.getStringArray((R.array.opinion))
        // stores the string from opinion in strings.xml

        val spinner = findViewById<Spinner>(R.id.spinChoice)
        // storing a reference to Spinner spinChoice in variable spinner

        val arrayAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, opinion)
        // using an ArrayAdapter that adapts the opinion array to the specified layout of a spinner (simple_spinner_dropdown_item)

        spinner.adapter = arrayAdapter
        // sets the spinners adapter to arrayAdapter

        val tvName = findViewById<TextView>(R.id.tvName)
        // storing a reference to TextView tvName in variable tvName

        val tvSuburb = findViewById<TextView>(R.id.tvSuburb)
        // storing a reference to TextView tvSuburb in variable tvSuburb

        val tvDate = findViewById<TextView>(R.id.tvDateVisited)
        // storing a reference to TextView tvDate in variable tvDate

        val rtbRating = findViewById<RatingBar>(R.id.rtbRating)
        // storing a reference to RatingBar rtbRating in variable rtbRating

        val info = intent.getParcelableExtra("info", Information::class.java)
        // gets the parcelable data from the intent using key info with type Information and is assigned to info

        info?.let {
            tvName.text = it.name
            tvSuburb.text = it.suburb
            tvDate.text = it.date
            rtbRating.rating = it.rating

            when (it.name) {
                "Chadstone" -> setImage(R.drawable.chadstone)
                "Melbourne Central" -> setImage(R.drawable.melbourne_central)
                "Waverly Gardens" -> setImage(R.drawable.waverly_gardens)
                "Fountain Gate" -> setImage(R.drawable.westfield_fountain_gate)
                // Did this using a function instead of just copying and pasting the long line multiple times. Just looks more neat
            }
        }
        /* sets the text of the respective TextViews with their respective data from the instance of Information that was received
        and the rating of the RatingBar. They are put into the scope function '.let' to make it so '?' only needs to be used once
        and 'it' can replace info. Then the when is used to set the ImageView depending on the name of the Information instance */
    }

    private fun setImage(drawable: Int) {
        val ivShoppingCentre = findViewById<ImageView>(R.id.ivShoppingCentre)

        ivShoppingCentre.setImageDrawable(AppCompatResources.getDrawable(this, drawable))
        /* setImageDrawable is used to set the image of ivShoppingCentre and will use the integer passed when
        the function is called */
    }
}