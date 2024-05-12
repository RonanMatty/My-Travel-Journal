package com.example.challenge_task2b_my_travel_journal

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.round
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val intent = Intent(this, DetailsActivity::class.java)

        val ivChadstone = findViewById<ImageView>(R.id.ivChadstone)
        val ivMelbourne = findViewById<ImageView>(R.id.ivMelbourne)
        val ivWaverly = findViewById<ImageView>(R.id.ivWaverlyGardens)
        val ivWestfield = findViewById<ImageView>(R.id.ivWestfield)

        val tvChadstoneName = findViewById<TextView>(R.id.tvChadstoneName)
        val tvChadstoneRating = findViewById<TextView>(R.id.tvChadstoneRating)

        val tvMelbourneName = findViewById<TextView>(R.id.tvMelbourneName)
        val tvMelbourneRating = findViewById<TextView>(R.id.tvMelbourneRating)

        val tvWaverlyName = findViewById<TextView>(R.id.tvWaverlyName)
        val tvWaverlyRating = findViewById<TextView>(R.id.tvWaverlyRating)

        val tvWestfieldName = findViewById<TextView>(R.id.tvWestfieldName)
        val tvWestfieldRating = findViewById<TextView>(R.id.tvWestfieldRating)

        var suburbValueChadstone = "Malvern East"
        var dateValueChadstone = "20/04/2024"

        var suburbValueMelb = "Melbourne"
        var dateValueMelb = "18/04/2024"

        var suburbValueWaverly = "Mulgrave"
        var dateValueWaverly = "14/04/2024"

        var suburbValueFountainGate = "Narre Warren"
        var dateValueCFountainGate = "16/04/2024"

        val chadstoneInfo = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { it ->
            if (it.resultCode == Activity.RESULT_OK) {
                it.data?.getParcelableExtra("newInfo", Information::class.java)?.let {
                    tvChadstoneName.text = it.name
                    if (it.rating.roundToInt().toFloat() == it.rating) {
                        tvChadstoneRating.text = it.rating.toInt().toString()
                    }
                    else {
                        tvChadstoneRating.text = it.rating.toString()
                    }

                    suburbValueChadstone = it.suburb
                    dateValueChadstone = it.date
                }
            }
        }

        val melbourneInfo = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { it ->
            if (it.resultCode == Activity.RESULT_OK) {
                it.data?.getParcelableExtra("newInfo", Information::class.java)?.let {
                    tvMelbourneName.text = it.name
                    if (it.rating.roundToInt().toFloat() == it.rating) {
                        tvMelbourneRating.text = it.rating.toInt().toString()
                    }
                    else {
                        tvMelbourneRating.text = it.rating.toString()
                    }

                    suburbValueMelb = it.suburb
                    dateValueMelb = it.date
                }
            }
        }

        val waverlyInfo = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { it ->
            if (it.resultCode == Activity.RESULT_OK) {
                it.data?.getParcelableExtra("newInfo", Information::class.java)?.let {
                    tvWaverlyName.text = it.name
                    if (it.rating.roundToInt().toFloat() == it.rating) {
                        tvWaverlyRating.text = it.rating.toInt().toString()
                    }
                    else {
                        tvWaverlyRating.text = it.rating.toString()
                    }
                    suburbValueWaverly = it.suburb
                    dateValueWaverly = it.date
                }
            }
        }

        val westfieldInfo = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { it ->
            if (it.resultCode == Activity.RESULT_OK) {
                it.data?.getParcelableExtra("newInfo", Information::class.java)?.let {
                    tvWestfieldName.text = it.name
                    if (it.rating.roundToInt().toFloat() == it.rating) {
                        tvWestfieldRating.text = it.rating.toInt().toString()
                    }
                    else {
                        tvWestfieldRating.text = it.rating.toString()
                    }

                    suburbValueFountainGate = it.suburb
                    dateValueCFountainGate = it.date
                }
            }
        }

        ivChadstone.setOnClickListener {
            intent.putExtra("info", Information(tvChadstoneName.text.toString(), suburbValueChadstone, dateValueChadstone, tvChadstoneRating.text.toString().toFloat(), 1))
            chadstoneInfo.launch(intent)
        }

        ivMelbourne.setOnClickListener {
            intent.putExtra("info", Information(tvMelbourneName.text.toString(), suburbValueMelb, dateValueMelb, tvMelbourneRating.text.toString().toFloat(), 2))
            melbourneInfo.launch(intent)
        }

        ivWaverly.setOnClickListener {
            intent.putExtra("info", Information(tvWaverlyName.text.toString(), suburbValueWaverly, dateValueWaverly, tvWaverlyRating.text.toString().toFloat(), 3))
            waverlyInfo.launch(intent)
        }

        ivWestfield.setOnClickListener {
            intent.putExtra("info", Information(tvWestfieldName.text.toString(), suburbValueFountainGate, dateValueCFountainGate, tvWestfieldRating.text.toString().toFloat(), 4))
            westfieldInfo.launch(intent)
        }
    }
}

