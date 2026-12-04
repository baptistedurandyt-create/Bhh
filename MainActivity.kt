package fr.glassclock

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(Color.BLACK)
        }

        val title = TextView(this).apply {
            text = "GlassClock"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val preview = TextView(this).apply {
            text = "18:58"
            textSize = 64f
            typeface = android.graphics.Typeface.create("sans-serif-condensed", android.graphics.Typeface.NORMAL)
            setTextColor(Color.argb(195, 220, 224, 232))
            gravity = Gravity.CENTER
            setShadowLayer(5f, 0f, 2f, Color.argb(130, 255, 255, 255))
            setPadding(0, 40, 0, 40)
        }

        val info = TextView(this).apply {
            text = "Ton widget horloge est prêt.\n\n1. Ajoute le widget GlassClock à ton écran d’accueil pour vérifier son apparence.\n2. Ouvre Good Lock > LockStar.\n3. Modifie l’écran verrouillé > Ajouter un widget > GlassClock.\n4. Place-le et ajuste sa taille.\n\nLa compatibilité de l’affichage dans LockStar dépend de la version de One UI et de LockStar."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
            setPadding(8, 12, 8, 12)
        }

        layout.addView(title)
        layout.addView(preview)
        layout.addView(info)
        setContentView(layout)
    }
}
