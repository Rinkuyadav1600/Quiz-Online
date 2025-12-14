package com.light.quizonline.activities

import android.os.Bundle
import android.text.TextUtils
import android.util.Patterns
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.light.quizonline.constants.Base
import com.light.quizonline.databinding.ActivityForgetPasswordBinding // Added import

class ForgetPasswordActivity : AppCompatActivity() {
  private var binding: ActivityForgetPasswordBinding? = null // Changed to nullable
    private lateinit var auth: FirebaseAuth
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityForgetPasswordBinding.inflate(layoutInflater)
        setContentView(binding!!.root) // Changed to non-null assertion and accessed root
        auth = Firebase.auth

        binding?.btnForgotPasswordSubmit?.setOnClickListener { resetPassword() }

        // Handle back press
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                finish()
            }
        })
    }

    private fun validateForm(email: String): Boolean {
        return when {
            TextUtils.isEmpty(email) || !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> { // Changed && to ||
                binding?.tilEmailForgetPassword?.error = "Enter valid email address"
                false
            }
            else -> {
                binding?.tilEmailForgetPassword?.error = null // Clear error
                true
            }
        }
    }

    private fun resetPassword() {
        val email = binding?.etForgotPasswordEmail?.text.toString()
        if (validateForm(email)) {
            val pb = Base.showProgressBar(this)
            auth.sendPasswordResetEmail(email).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    pb.cancel()
                    binding?.tilEmailForgetPassword?.visibility = View.GONE
                    binding?.tvSubmitMsg?.visibility = View.VISIBLE
                    binding?.btnForgotPasswordSubmit?.visibility = View.GONE
                } else {
                    pb.cancel()
                    Base.showToast(this, "Can not reset your password. Try after sometime")
                }
            }
        }
    }

    // Removed deprecated onBackPressed
}