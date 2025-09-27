package com.example.lab_week_01

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Logic from the second onCreate should be merged here
        val nameDisplay = findViewById<TextView>(R.id.name_display)
        val nameInput = findViewById<TextInputEditText>(R.id.name_input) // Moved declaration here
        val studentNumberInput = findViewById<TextInputEditText>(R.id.student_number_input)
        val studentNumberWrapper = findViewById<TextInputLayout>(R.id.student_number_wrapper)
        val submitButton = findViewById<Button>(R.id.name_submit)

        submitButton.setOnClickListener {
            val name = nameInput.text.toString()
            val studentNumber = studentNumberInput.text.toString()

            if (studentNumber.length != 11) {
                studentNumberWrapper.error = getString(R.string.student_number_error)
            } else {
                studentNumberWrapper.error = null
                nameDisplay.text = "Hello $name! Your student number is $studentNumber"

            }
        }
    }
}
