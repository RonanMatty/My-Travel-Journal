package com.example.challenge_task2b_my_travel_journal


import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.clearText
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.typeText
import androidx.test.espresso.assertion.ViewAssertions
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class MyTravelJournalTest {

    private var imageViewChadstone = 0
    private var editTextName = 0
    private var textViewChadstoneName = 0

    @get:Rule
    var activityRule: ActivityScenarioRule<MainActivity> = ActivityScenarioRule(MainActivity::class.java)

    @Before
    fun initViews() {
        imageViewChadstone = R.id.ivChadstone
        editTextName = R.id.etName
        textViewChadstoneName = R.id.tvChadstoneName
    }


    @Test
    fun checkChangeNameInDetailsChangesNameInMain() {
        onView(withId(imageViewChadstone)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("Chadstone Shopping Centre"), closeSoftKeyboard())
        pressBack()
        onView(withId(textViewChadstoneName)).check(ViewAssertions.matches(withText("Chadstone Shopping Centre")))

    }

}