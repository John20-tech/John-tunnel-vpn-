package com.johntunnel.app

import android.app.Activity
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

class MainActivity : Activity() {
    private val backgroundColor = Color.rgb(17, 24, 39)
    private val surfaceColor = Color.rgb(31, 41, 55)
    private val primaryColor = Color.rgb(50, 214, 160)
    private val textColor = Color.rgb(243, 244, 246)
    private val secondaryTextColor = Color.rgb(156, 163, 175)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = backgroundColor
        window.navigationBarColor = backgroundColor
        window.decorView.systemUiVisibility = 0

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(24), dp(28), dp(24), dp(24))
            setBackgroundColor(backgroundColor)
        }

        content.addView(
            label("JOHN TUNNEL", 13, primaryColor, bold = true),
            spacedParams(bottom = 14),
        )
        content.addView(
            label("Tunnel privé,\nà votre rythme.", 30, textColor, bold = true),
            spacedParams(bottom = 12),
        )
        content.addView(
            label(
                "Interface de démonstration pour préparer la configuration de votre serveur.",
                16,
                secondaryTextColor,
            ),
            spacedParams(bottom = 28),
        )

        val statusCard = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = roundedBackground(surfaceColor, 18)
        }
        statusCard.addView(label("ÉTAT", 12, secondaryTextColor, bold = true))
        statusCard.addView(
            label("Moteur VPN non installé", 19, textColor, bold = true),
            spacedParams(top = 8, bottom = 6),
        )
        statusCard.addView(
            label(
                "Aucun tunnel n’est démarré dans cette version.",
                14,
                secondaryTextColor,
            ),
        )
        content.addView(statusCard, spacedParams(bottom = 28))

        content.addView(
            label("HÔTE DU SERVEUR", 12, secondaryTextColor, bold = true),
            spacedParams(bottom = 10),
        )
        val hostField = EditText(this).apply {
            setText("maxit-mobile.orange.bf")
            setTextColor(textColor)
            setHintTextColor(secondaryTextColor)
            textSize = 16f
            singleLine = true
            inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_URI
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = roundedBackground(surfaceColor, 12, Color.rgb(75, 85, 99))
            contentDescription = "Hôte du serveur"
        }
        content.addView(hostField, spacedParams(bottom = 12))

        val connectButton = Button(this).apply {
            text = "Connexion indisponible"
            isEnabled = false
            backgroundTintList = ColorStateList.valueOf(Color.rgb(75, 85, 99))
            setTextColor(secondaryTextColor)
            textSize = 15f
            minHeight = dp(52)
            contentDescription = "Connexion indisponible : moteur VPN absent"
        }
        content.addView(connectButton, spacedParams(bottom = 22))

        val notice = label(
            "Cette démo ne crée pas de connexion VPN et n’envoie aucune donnée à l’hôte indiqué. " +
                "Un moteur VPN et une configuration autorisée seront nécessaires pour activer le tunnel.",
            14,
            secondaryTextColor,
        )
        content.addView(notice)

        val scrollView = ScrollView(this).apply {
            addView(
                content,
                ScrollView.LayoutParams(
                    ScrollView.LayoutParams.MATCH_PARENT,
                    ScrollView.LayoutParams.WRAP_CONTENT,
                ),
            )
        }
        setContentView(scrollView)
    }

    private fun label(
        text: String,
        sizeSp: Int,
        color: Int,
        bold: Boolean = false,
    ) = TextView(this).apply {
        this.text = text
        textSize = sizeSp.toFloat()
        setTextColor(color)
        if (bold) setTypeface(typeface, Typeface.BOLD)
        gravity = Gravity.START
        setLineSpacing(dp(3).toFloat(), 1f)
    }

    private fun spacedParams(
        top: Int = 0,
        bottom: Int = 0,
    ) = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT,
    ).apply {
        topMargin = dp(top)
        bottomMargin = dp(bottom)
    }

    private fun roundedBackground(
        color: Int,
        radiusDp: Int,
        strokeColor: Int? = null,
    ) = GradientDrawable().apply {
        setColor(color)
        cornerRadius = dp(radiusDp).toFloat()
        strokeColor?.let { setStroke(dp(1), it) }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
