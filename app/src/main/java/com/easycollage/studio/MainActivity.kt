package com.easycollage.studio

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(28, 48, 28, 28)
            setBackgroundColor(Color.rgb(247, 249, 247))
        }

        val title = TextView(this).apply {
            text = "EasyCollage Studio"
            textSize = 28f
            setTextColor(Color.rgb(25, 91, 52))
            gravity = Gravity.CENTER
        }
        page.addView(title, matchWidth())

        val subtitle = TextView(this).apply {
            text = "Create. Edit. Combine. Share."
            textSize = 15f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 30)
        }
        page.addView(subtitle, matchWidth())

        addFeatureButton(page, "Photo Editor", "Photo editing tools are coming next.")
        addFeatureButton(page, "Collage Maker", "Choose photos and arrange a collage.")
        addFeatureButton(page, "Video Editor", "Combine photos and video clips.")
        addFeatureButton(page, "My Projects", "Your saved projects will appear here.")

        val note = TextView(this).apply {
            text = "Starter build • Works without an account"
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        page.addView(note, matchWidth())
        setContentView(page)
    }

    private fun addFeatureButton(parent: LinearLayout, label: String, message: String) {
        val button = Button(this).apply {
            text = label
            isAllCaps = false
            setOnClickListener {
                android.widget.Toast.makeText(this@MainActivity, message, android.widget.Toast.LENGTH_SHORT).show()
            }
        }
        val params = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        ).apply { bottomMargin = 12 }
        parent.addView(button, params)
    }

    private fun matchWidth() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )
}
