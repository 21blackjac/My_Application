package com.example.myapplication

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.ProgressBar
import android.widget.RadioGroup
import android.widget.SeekBar
import android.widget.Spinner
import android.widget.Switch
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class WidgetsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_widgets)

        val result = findViewById<TextView>(R.id.widgetResult)
        val nameInput = findViewById<android.widget.EditText>(R.id.nameInput)
        val checkBox = findViewById<CheckBox>(R.id.sampleCheckBox)
        val radioGroup = findViewById<RadioGroup>(R.id.sampleRadioGroup)
        val sampleSwitch = findViewById<Switch>(R.id.sampleSwitch)
        val seekBar = findViewById<SeekBar>(R.id.sampleSeekBar)
        val progress = findViewById<ProgressBar>(R.id.sampleProgress)
        val spinner = findViewById<Spinner>(R.id.sampleSpinner)

        spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            listOf("Choose a fruit", "Apple", "Banana", "Orange")
        )
        spinner.setSelection(0)

        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, value: Int, fromUser: Boolean) {
                progress.progress = value
                findViewById<TextView>(R.id.seekValue).text = "Slider value: $value%"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) = Unit
            override fun onStopTrackingTouch(seekBar: SeekBar?) = Unit
        })

        findViewById<Button>(R.id.showButton).setOnClickListener {
            val selectedRadio = when (radioGroup.checkedRadioButtonId) {
                R.id.radioBeginner -> "Beginner"
                R.id.radioIntermediate -> "Intermediate"
                else -> "None"
            }
            val fruit = if (spinner.selectedItemPosition == 0) "no fruit" else spinner.selectedItem.toString()
            val name = nameInput.text.toString().ifBlank { "friend" }
            result.text = "Hello, $name! Checkbox: ${if (checkBox.isChecked) "checked" else "unchecked"}; " +
                "level: $selectedRadio; switch: ${if (sampleSwitch.isChecked) "on" else "off"}; fruit: $fruit."
        }
        findViewById<Button>(R.id.toastButton).setOnClickListener {
            Toast.makeText(this, "Button tapped!", Toast.LENGTH_SHORT).show()
        }
        PageNav.bind(this, PageNav.WIDGETS)
    }
}
