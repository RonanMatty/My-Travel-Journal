package com.example.challenge_task2b_my_travel_journal

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import com.google.android.material.snackbar.Snackbar


class DetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val newIntent = Intent(this, MainActivity::class.java)

        val etName = findViewById<EditText>(R.id.etName)
        val etSuburb = findViewById<EditText>(R.id.etSuburb)
        val etDate = findViewById<EditText>(R.id.etDate)
        val rtbRating = findViewById<RatingBar>(R.id.rtbRating)

        val info = intent.getParcelableExtra("info", Information::class.java)

        info?.let {
            etName.setText(it.name)
            etSuburb.setText(it.suburb)
            etDate.setText(it.date)
            rtbRating.rating = it.rating

            when (it.picID) {
                1 -> setImage(R.drawable.chadstone)
                2 -> setImage(R.drawable.melbourne_central)
                3 -> setImage(R.drawable.waverly_gardens)
                4 -> setImage(R.drawable.westfield_fountain_gate)
            }
        }

        val onBackPressedCallback = object:OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val newInfo = info?.let { Information(etName.text.toString(), etSuburb.text.toString(), etDate.text.toString(), rtbRating.rating, it.picID) }
                setResult(RESULT_OK, newIntent.putExtra("newInfo", newInfo))
                if (checkDate(etDate.text.toString())) {
                    Toast.makeText(this@DetailsActivity,"${etName.text} has been updated", Toast.LENGTH_SHORT).show()
                    finish()
                }
                else {
                    etDate.error = "!"
                    Snackbar.make(etDate, "Use format: dd/MM/yyyy", Snackbar.LENGTH_SHORT).show()
                }
            }
        }
        onBackPressedDispatcher.addCallback(onBackPressedCallback)
    }

    private fun checkDate (date: String): Boolean {
        return date.matches("\\d{2}/\\d{2}/\\d{4}".toRegex())
    }

    private fun setImage(drawable: Int) {
        val ivShoppingCentre = findViewById<ImageView>(R.id.ivShoppingCentre)

        ivShoppingCentre.setImageDrawable(AppCompatResources.getDrawable(this, drawable))
    }
}
