package com.galaxy.panictimer

import android.content.Context
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.*
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import java.util.*

class PanicWidget : GlanceAppWidget() {

    // Alterado de provideContent para provideGlance para satisfazer a nova versão
    override suspend fun provideGlance(context: Context, id: GlanceId) {

        provideContent {
            val calendar = Calendar.getInstance()
            val semana = calendar.get(Calendar.WEEK_OF_YEAR)

            Column(
                modifier = GlanceModifier
                    .fillMaxSize()
                    .background(ColorProvider(R.color.panic_space))
                    .padding(8.dp),
                horizontalAlignment = Alignment.Horizontal.CenterHorizontally,
                verticalAlignment = Alignment.Vertical.CenterVertically
            ) {
                Text(
                    text = "SEMANA",
                    style = TextStyle(
                        color = ColorProvider(R.color.panic_yellow),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                )
                Text(
                    text = semana.toString(),
                    style = TextStyle(
                        color = ColorProvider(R.color.panic_white),
                        fontSize = 48.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
        }
    }
}

class PanicWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = PanicWidget()
}