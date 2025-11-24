package com.example.maillist

data class Email(
    val sender: String,
    val title: String,
    val time: String,
    var starred: Boolean = false
) {
    val initial: Char get() = sender.firstOrNull()?.uppercaseChar() ?: '?'
}
