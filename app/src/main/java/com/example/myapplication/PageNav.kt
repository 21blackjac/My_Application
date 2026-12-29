package com.example.myapplication

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.widget.TextView

object PageNav {
    const val PHOTOS = 0
    const val CALCULATOR = 1
    const val CONTACTS = 2
    const val WIDGETS = 3

    fun bind(activity: Activity, selected: Int) {
        val tabs = listOf(
            activity.findViewById<TextView>(R.id.navPhotos) to PhotosActivity::class.java,
            activity.findViewById<TextView>(R.id.navCalculator) to MainActivity::class.java,
            activity.findViewById<TextView>(R.id.navContacts) to CrudActivity::class.java,
            activity.findViewById<TextView>(R.id.navWidgets) to WidgetsActivity::class.java
        )
        val selectedColor = activity.getColor(R.color.nav_selected)
        val normalColor = activity.getColor(R.color.nav_normal)
        tabs.forEachIndexed { index, (tab, destination) ->
            val isSelected = index == selected
            tab.setTextColor(if (isSelected) selectedColor else normalColor)
            tab.setTypeface(null, if (isSelected) Typeface.BOLD else Typeface.NORMAL)
            tab.setOnClickListener {
                if (activity.javaClass == destination) return@setOnClickListener
                activity.startActivity(
                    Intent(activity, destination).addFlags(
                        Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    )
                )
            }
        }
    }
}


