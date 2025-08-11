package com.example.jetpackapplication

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

class SharedPrefUtils(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

    fun savedUserProfile(username: String, email: String, bio: String, phoneNumber: String){
        prefs.edit {
            putString("username", username)
                .putString("email", email)
                .putString("bio", bio)
                .putString("phoneNumber", phoneNumber)
        }
    }

    fun getUserProfile() : UserProfile{
        return UserProfile(
            username = prefs.getString("username", "") ?: "",
            email = prefs.getString("email", "") ?: "",
            bio = prefs.getString("bio","") ?: "",
            phoneNumber = prefs.getString("phoneNumber", "") ?: ""
        )
    }

    data class UserProfile(
        val username: String,
        val email: String,
        val bio: String,
        val phoneNumber: String
    )
}