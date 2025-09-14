package com.example.i221409

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.WindowInsetsControllerCompat
import java.util.*

class SignUpActivity : AppCompatActivity() {

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup)

        // set status bar color and icon contrast (dark bg => white icons)
        window.statusBarColor = ContextCompat.getColor(this, R.color.signup_bg)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false

        // tint custom status bar icons/text to white (if using included custom_status_bar)
        setCustomStatusBarWhite()

        // back arrow behavior
        findViewById<ImageView>(R.id.iv_back).setOnClickListener {
            finish()
        }

        // password toggle
        val etPassword = findViewById<EditText>(R.id.et_password)
        val ivEye = findViewById<ImageView>(R.id.iv_eye)
        ivEye.setOnClickListener {
            togglePasswordVisibility(etPassword, ivEye)
        }

        // DOB opens a DatePicker
        val etDob = findViewById<EditText>(R.id.et_dob)
        etDob.setOnClickListener {
            showDatePicker(etDob)
        }

        // Create account button (for now navigate to MainActivity or Login)
        findViewById<Button>(R.id.btn_create_account).setOnClickListener {
            // Optional: validate fields before navigating
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun togglePasswordVisibility(et: EditText, iv: ImageView) {
        isPasswordVisible = !isPasswordVisible
        if (isPasswordVisible) {
            et.transformationMethod = HideReturnsTransformationMethod.getInstance()
            iv.setImageResource(R.drawable.ic_eye_on)
        } else {
            et.transformationMethod = PasswordTransformationMethod.getInstance()
            iv.setImageResource(R.drawable.ic_eye_off)
        }
        // move the cursor to the end
        et.setSelection(et.text?.length ?: 0)
    }

    private fun showDatePicker(target: EditText) {
        val c = Calendar.getInstance()
        val year = c.get(Calendar.YEAR)
        val month = c.get(Calendar.MONTH)
        val day = c.get(Calendar.DAY_OF_MONTH)

        val dpd = DatePickerDialog(this, { _, y, m, d ->
            // format as DD/MM/YYYY
            val formatted = String.format(Locale.getDefault(), "%02d/%02d/%04d", d, m + 1, y)
            target.setText(formatted)
        }, year, month, day)

        dpd.show()
    }

    private fun setCustomStatusBarWhite() {
        // If your custom_status_bar contains these ids, tint them white
        val white = ContextCompat.getColor(this, R.color.white)
        findViewById<TextView?>(R.id.tv_time)?.setTextColor(white)
        findViewById<ImageView?>(R.id.iv_circle)?.setColorFilter(white)
        findViewById<ImageView?>(R.id.iv_signal)?.setColorFilter(white)
        findViewById<ImageView?>(R.id.iv_wifi)?.setColorFilter(white)
        findViewById<ImageView?>(R.id.iv_battery)?.setColorFilter(white)
    }
}
