package com.example.maillist

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var lvEmails: ListView
    private lateinit var btnNew: ImageButton

    private lateinit var adapter: EmailAdapter
    private val emails = mutableListOf<Email>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lvEmails = findViewById(R.id.lvEmails)
        btnNew = findViewById(R.id.btnNew)

        // Dữ liệu mẫu giống Gmail
        emails.addAll(
            listOf(
                Email("Edurila.com",
                    "Flash Sale 90% - Only today!",
                    "12:34 PM"),
                Email("Chris Abad",
                    "Your weekly report is here",
                    "11:22 AM"),
                Email("Tuto.com",
                    "Free training courses and tutorials",
                    "11:04 AM"),
                Email("support",
                    "Your service status update",
                    "10:26 AM"),
                Email("Matt from Ionic",
                    "The New Ionic Creator is here!",
                    "09:45 AM")
            )
        )

        adapter = EmailAdapter(this, emails)
        lvEmails.adapter = adapter

        // Click vào 1 mail: chỉ hiển thị Toast demo
        lvEmails.setOnItemClickListener { _, _, position, _ ->
            val e = emails[position]
            Toast.makeText(this, "Open mail: ${e.sender}", Toast.LENGTH_SHORT).show()
        }

        // Nút soạn mail
        btnNew.setOnClickListener {
            Toast.makeText(this, "Compose new mail (demo)", Toast.LENGTH_SHORT).show()
        }
    }
}
