package com.example.chatbot

import android.os.Message
import androidx.compose.ui.semantics.Role

data class MessageModel(
    val message: String,
    val role: String,
)
