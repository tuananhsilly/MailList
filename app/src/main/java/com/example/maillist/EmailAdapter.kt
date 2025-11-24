package com.example.maillist

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView

class EmailAdapter(
    context: Context,
    private val emails: MutableList<Email>
) : ArrayAdapter<Email>(context, 0, emails) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_email, parent, false)

        val email = emails[position]

        val tvAvatar: TextView = view.findViewById(R.id.tvAvatar)
        val tvSender: TextView = view.findViewById(R.id.tvSender)
        val tvTitle: TextView = view.findViewById(R.id.tvTitle)
        val tvTime: TextView = view.findViewById(R.id.tvTime)
        val imgStar: ImageView = view.findViewById(R.id.imgStar)

        tvAvatar.text = email.initial.toString()
        tvSender.text = email.sender
        tvTitle.text = email.title
        tvTime.text = email.time

        imgStar.setImageResource(
            if (email.starred)
                android.R.drawable.btn_star_big_on
            else
                android.R.drawable.btn_star_big_off
        )

        imgStar.setOnClickListener {
            email.starred = !email.starred
            notifyDataSetChanged()
        }

        return view
    }
}
