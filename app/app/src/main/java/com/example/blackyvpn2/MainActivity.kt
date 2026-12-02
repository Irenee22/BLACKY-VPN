package com.example.blackyvpn2

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var contentLayout: LinearLayout
    private lateinit var titleText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(5, 17, 34)
        window.navigationBarColor = Color.rgb(5, 17, 34)

        contentLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 40, 40, 40)
            setBackgroundColor(Color.rgb(5, 17, 34))
        }

        titleText = TextView(this).apply {
            text = "BLACKY VPN"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 20)
        }

        contentLayout.addView(titleText)

        val subtitle = TextView(this).apply {
            text = "CONNEXION VPN SÉCURISÉE"
            textSize = 14f
            setTextColor(Color.rgb(32, 164, 255))
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 30)
        }

        contentLayout.addView(subtitle)

        addMenuButton("ACCUEIL", "HOME")
        addMenuButton("CONFIGURATIONS", "CONFIGS")
        addMenuButton("JOURNAUX", "LOGS")
        addMenuButton("VLESS", "VLESS")
        addMenuButton("VMESS", "VMESS")
        addMenuButton("SSH", "SSH")
        addMenuButton("WIREGUARD", "WIREGUARD")
        addMenuButton("PLUS", "MORE")
    }

    private fun addMenuButton(label: String, page: String) {
        val button = Button(this).apply {
            text = label
            textSize = 15f
            setTextColor(Color.WHITE)
            setBackgroundColor(Color.rgb(25, 145, 255))
            setOnClickListener {
                showPage(page)
            }
        }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )

        params.setMargins(0, 8, 0, 8)
        contentLayout.addView(button, params)

        setContentView(contentLayout)
    }

    private fun showPage(type: String) {
        titleText.text = "BLACKY VPN - $type"
    }
}

