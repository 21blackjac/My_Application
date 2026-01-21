package com.example.myapplication

import android.content.pm.PackageManager
import android.Manifest
import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val tvSystemStatus = findViewById<TextView>(R.id.tvSystemStatus)
        val tvAppList = findViewById<TextView>(R.id.tvAppList)

        tvSystemStatus.text = "🔍 Analyse des applications installées..."

        val pm = packageManager
        val packages = pm.getInstalledPackages(PackageManager.GET_PERMISSIONS)

        val result = StringBuilder()

        for (pkg in packages) {
            val permissions = pkg.requestedPermissions ?: continue

            var hasCam = false
            var hasMic = false
            var hasGps = false

            for (perm in permissions) {
                when (perm) {
                    Manifest.permission.CAMERA -> hasCam = true
                    Manifest.permission.RECORD_AUDIO -> hasMic = true
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION -> hasGps = true
                }
            }

            if (hasCam || hasMic || hasGps) {
                result.append(pkg.packageName)

                result.append("  (")
                if (hasCam) result.append("CAM ")
                if (hasMic) result.append("MIC ")
                if (hasGps) result.append("GPS ")
                result.append(")\n")
            }
        }

        if (result.isEmpty()) {
            tvAppList.text = "Aucune application sensible détectée."
        } else {
            tvAppList.text = result.toString()
        }

        tvSystemStatus.text = "✔ Analyse terminée"
    }
}
