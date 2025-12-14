package com.example.twoscreens

import android.content.Intent
import android.os.Bundle
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.twoscreens.worker.AirSenseWorker
import java.util.concurrent.TimeUnit
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.twoscreens.data.ThemePreferenceManager
import com.example.twoscreens.ui.theme.AppTheme
import com.example.twoscreens.ui.SettingsActivity
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch


class MainActivity : ComponentActivity() {

    private lateinit var themeManager: ThemePreferenceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         themeManager = ThemePreferenceManager(applicationContext)
        val periodicWork = PeriodicWorkRequestBuilder<AirSenseWorker>(
            15, TimeUnit.MINUTES
        ).build()

        WorkManager.getInstance(this)
            .enqueueUniquePeriodicWork(
                "periodic_log",
                ExistingPeriodicWorkPolicy.KEEP,
                periodicWork
            )

        //  Tareas únicas para demostración
        repeat(5) { i ->
            val immediateWork = OneTimeWorkRequestBuilder<AirSenseWorker>()
                .setInitialDelay((i * 30).toLong(), TimeUnit.SECONDS)
                .addTag("demo_$i")
                .build()
            WorkManager.getInstance(this).enqueue(immediateWork)
        }
        setContent {
            // El Flow de DataStore reactiva la recomposición al cambiar
            val isDark by themeManager.isDarkMode.collectAsState(initial = false)

            AppTheme(useDarkTheme = isDark) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaPrincipal()
                }
            }
        }
    }


    @Composable
    fun PantallaPrincipal() {
        val context = LocalContext.current
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Pantalla Principal")
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                context.startActivity(Intent(context, SettingsActivity::class.java))
            }) {
                Text("Ir a Configuración")
            }
        }
    }

}
