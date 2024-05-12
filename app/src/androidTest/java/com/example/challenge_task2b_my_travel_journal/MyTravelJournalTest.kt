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
    private var imageViewMelbourne = 0
    private var imageViewWaverly = 0
    private var imageViewWestfield = 0

    private var textViewChadstoneName = 0
    private var textViewMelbourneName = 0
    private var textViewWaverlyName = 0
    private var textViewWestfieldName = 0

    private var editTextName = 0
    private var editTextSuburb = 0
    private var editTextDate = 0

    @get:Rule
    var activityRule: ActivityScenarioRule<MainActivity> = ActivityScenarioRule(MainActivity::class.java)

    @Before
    fun initViews() {
        imageViewChadstone = R.id.ivChadstone
        imageViewMelbourne = R.id.ivMelbourne
        imageViewWaverly = R.id.ivWaverlyGardens
        imageViewWestfield = R.id.ivWestfield

        textViewChadstoneName = R.id.tvChadstoneName
        textViewMelbourneName = R.id.tvMelbourneName
        textViewWaverlyName = R.id.tvWaverlyName
        textViewWestfieldName = R.id.tvWestfieldName

        editTextName = R.id.etName
        editTextDate = R.id.etDate
        editTextSuburb = R.id.etSuburb
    }
    @Test
    fun checkChangeNameInDetailsChangesNameInMainForChadstone() {
        onView(withId(imageViewChadstone)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("Chadstone Shopping Centre"), closeSoftKeyboard())

        pressBack()

        onView(withId(textViewChadstoneName)).check(ViewAssertions.matches(withText("Chadstone Shopping Centre")))
    }
    @Test
    fun checkChangeNameInDetailsChangesNameInMainForMelbourne() {
        onView(withId(imageViewMelbourne)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("Melbourne Shopping Centre"), closeSoftKeyboard())

        pressBack()

        onView(withId(textViewMelbourneName)).check(ViewAssertions.matches(withText("Melbourne Shopping Centre")))
    }
    @Test
    fun checkChangeNameInDetailsChangesNameInMainForWaverly() {
        onView(withId(imageViewWaverly)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("Waverly Shopping Centre"), closeSoftKeyboard())

        pressBack()

        onView(withId(textViewWaverlyName)).check(ViewAssertions.matches(withText("Waverly Shopping Centre")))
    }
    @Test
    fun checkChangeNameInDetailsChangesNameInMainForWestfield() {
        onView(withId(imageViewWestfield)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("Westfield Shopping Centre"), closeSoftKeyboard())

        pressBack()

        onView(withId(textViewWestfieldName)).check(ViewAssertions.matches(withText("Westfield Shopping Centre")))
    }
    @Test
    fun checkThatTextIsSavedInDetailsForChadstone() {
        onView(withId(imageViewChadstone)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("testing name change"), closeSoftKeyboard())
        onView(withId(editTextSuburb)).perform(clearText(), typeText("testing suburb change"), closeSoftKeyboard())
        onView(withId(editTextDate)).perform(clearText(), typeText("01/01/2024"), closeSoftKeyboard())

        pressBack()
        onView(withId(imageViewChadstone)).perform(click())

        onView(withId(editTextName)).check(ViewAssertions.matches(withText("testing name change")))
        onView(withId(editTextSuburb)).check(ViewAssertions.matches(withText("testing suburb change")))
        onView(withId(editTextDate)).check(ViewAssertions.matches(withText("01/01/2024")))
    }
    @Test
    fun checkThatTextIsSavedInDetailsForMelbourne() {
        onView(withId(imageViewMelbourne)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("testing name change"), closeSoftKeyboard())
        onView(withId(editTextSuburb)).perform(clearText(), typeText("testing suburb change"), closeSoftKeyboard())
        onView(withId(editTextDate)).perform(clearText(), typeText("01/01/2024"), closeSoftKeyboard())

        pressBack()
        onView(withId(imageViewMelbourne)).perform(click())

        onView(withId(editTextName)).check(ViewAssertions.matches(withText("testing name change")))
        onView(withId(editTextSuburb)).check(ViewAssertions.matches(withText("testing suburb change")))
        onView(withId(editTextDate)).check(ViewAssertions.matches(withText("01/01/2024")))
    }
    @Test
    fun checkThatTextIsSavedInDetailsForWaverly() {
        onView(withId(imageViewWaverly)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("testing name change"), closeSoftKeyboard())
        onView(withId(editTextSuburb)).perform(clearText(), typeText("testing suburb change"), closeSoftKeyboard())
        onView(withId(editTextDate)).perform(clearText(), typeText("01/01/2024"), closeSoftKeyboard())

        pressBack()
        onView(withId(imageViewWaverly)).perform(click())

        onView(withId(editTextName)).check(ViewAssertions.matches(withText("testing name change")))
        onView(withId(editTextSuburb)).check(ViewAssertions.matches(withText("testing suburb change")))
        onView(withId(editTextDate)).check(ViewAssertions.matches(withText("01/01/2024")))
    }
    @Test
    fun checkThatTextIsSavedInDetailsForWestfield() {
        onView(withId(imageViewWestfield)).perform(click())
        onView(withId(editTextName)).perform(clearText(), typeText("testing name change"), closeSoftKeyboard())
        onView(withId(editTextSuburb)).perform(clearText(), typeText("testing suburb change"), closeSoftKeyboard())
        onView(withId(editTextDate)).perform(clearText(), typeText("01/01/2024"), closeSoftKeyboard())

        pressBack()
        onView(withId(imageViewWestfield)).perform(click())

        onView(withId(editTextName)).check(ViewAssertions.matches(withText("testing name change")))
        onView(withId(editTextSuburb)).check(ViewAssertions.matches(withText("testing suburb change")))
        onView(withId(editTextDate)).check(ViewAssertions.matches(withText("01/01/2024")))
    }
}