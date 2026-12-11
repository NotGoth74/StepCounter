package com.example.stepcounter

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : Activity(), SensorEventListener {

    private lateinit var sensorManager: SensorManager
    private lateinit var store: StepStore
    private lateinit var stepsText: TextView
    private lateinit var statusText: TextView
    private lateinit var resetButton: Button

    private var stepSensor: Sensor? = null
    private var lastTotal: Int? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        stepsText = findViewById(R.id.stepsText)
        statusText = findViewById(R.id.statusText)
        resetButton = findViewById(R.id.resetButton)

        store = StepStore(this)
        sensorManager = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        stepSensor = sensorManager.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)

        resetButton.setOnClickListener {
            val total = lastTotal ?: return@setOnClickListener
            store.reset(total)
            stepsText.text = "0"
            statusText.text = "Conteo reiniciado. Camina para registrar nuevos pasos."
        }

        if (stepSensor == null) {
            statusText.text = "Tu dispositivo no cuenta con el sensor de pasos."
            resetButton.isEnabled = false
        } else if (!hasPermission()) {
            statusText.text = "Se necesita permiso de actividad física para contar pasos."
            requestPermissions(arrayOf(Manifest.permission.ACTIVITY_RECOGNITION), REQUEST_CODE)
        } else {
            statusText.text = "Camina con el teléfono para contar pasos."
        }
    }

    private fun hasPermission(): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.Q ||
            checkSelfPermission(Manifest.permission.ACTIVITY_RECOGNITION) ==
            PackageManager.PERMISSION_GRANTED

    override fun onResume() {
        super.onResume()
        startListening()
    }

    override fun onPause() {
        super.onPause()
        sensorManager.unregisterListener(this)
    }

    private fun startListening() {
        val sensor = stepSensor ?: return
        if (hasPermission()) {
            val registered = sensorManager.registerListener(
                this, sensor, SensorManager.SENSOR_DELAY_UI
            )
            statusText.text = if (registered) {
                "Camina con el teléfono para contar pasos."
            } else {
                "No fue posible iniciar el sensor de pasos."
            }
        } else {
            statusText.text = "Permite la actividad física para usar el contador."
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == REQUEST_CODE) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startListening()
            } else {
                statusText.text = "Permiso denegado. Actívalo en Ajustes para contar pasos."
            }
        }
    }

    override fun onSensorChanged(event: SensorEvent) {
        if (event.sensor.type != Sensor.TYPE_STEP_COUNTER) return
        val total = event.values[0].toInt()
        lastTotal = total
        stepsText.text = store.stepsToday(total).toString()
        resetButton.isEnabled = true
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit

    private companion object {
        const val REQUEST_CODE = 1
    }
}
