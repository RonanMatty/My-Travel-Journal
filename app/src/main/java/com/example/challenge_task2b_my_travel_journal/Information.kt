package com.example.challenge_task2b_my_travel_journal

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Information(val name: String, val suburb: String, val date: String, val rating: Float, val picID: Int): Parcelable
