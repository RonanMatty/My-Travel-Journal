package com.example.pass_task2a_wish_you_were_here

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Information(val name: String, val suburb: String, val date: String, val rating: Float): Parcelable
// a parcelable data class called Information that has the properties name, suburb, date and rating