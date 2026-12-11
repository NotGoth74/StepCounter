package com.example.stepcounter

import android.content.Context
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * TYPE_STEP_COUNTER entrega pasos acumulados desde el último arranque del teléfono.
 * Conservamos una referencia (baseline) por fecha para obtener el conteo relativo.
 * El primer día se empieza a contar desde la primera lectura, no desde medianoche.
 */
class StepStore(context: Context) {
    private val prefs = context.getSharedPreferences("steps", Context.MODE_PRIVATE)

    private fun today(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    fun stepsToday(totalSinceBoot: Int): Int {
        var baseline = prefs.getInt(KEY_BASELINE, -1)
        val savedDate = prefs.getString(KEY_DATE, null)

        if (savedDate != today() || baseline < 0) {
            baseline = totalSinceBoot
            save(baseline)
        } else if (totalSinceBoot < baseline) {
            // El dispositivo se reinició: el contador acumulado volvió a cero.
            baseline = 0
            save(baseline)
        }
        return (totalSinceBoot - baseline).coerceAtLeast(0)
    }

    fun reset(totalSinceBoot: Int) = save(totalSinceBoot)

    private fun save(baseline: Int) {
        prefs.edit()
            .putInt(KEY_BASELINE, baseline)
            .putString(KEY_DATE, today())
            .apply()
    }

    private companion object {
        const val KEY_BASELINE = "baseline"
        const val KEY_DATE = "date"
    }
}
