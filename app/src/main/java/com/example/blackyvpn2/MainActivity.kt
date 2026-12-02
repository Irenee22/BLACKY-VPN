
package com.example.blackyvpn2

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var contentLayout: LinearLayout
    private lateinit var titleText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        contentLayout = LinearLayout(this)
        contentLayout.orientation = LinearLayout.VERTICAL
        contentLayout.setPadding(40, 40, 40, 40)

        titleText = TextView(this)
        titleText.text = "BLACKY-VPN"
        titleText.textSize = 24f
        contentLayout.addView(titleText)

        val btnVless = Button(this)
        btnVless.text = "VLESS"
        btnVless.setOnClickListener { showPage("VLESS") }
        contentLayout.addView(btnVless)

        val btnVmess = Button(this)
        btnVmess.text = "VMESS"
        btnVmess.setOnClickListener { showPage("VMESS") }
        contentLayout.addView(btnVmess)

        val btnSsh = Button(this)
        btnSsh.text = "SSH"
        btnSsh.setOnClickListener { showPage("SSH") }
        contentLayout.addView(btnSsh)

        val btnWg = Button(this)
        btnWg.text = "WIREGUARD"
        btnWg.setOnClickListener { showPage("WIREGUARD") }
        contentLayout.addView(btnWg)

        val btnMore = Button(this)
        btnMore.text = "MORE"
        btnMore.setOnClickListener { showPage("MORE") }
        contentLayout.addView(btnMore)

        setContentView(contentLayout)
    }

    private fun showPage(type: String) {
        titleText.text = "BLACKY-VPN - $type"
    }
}
