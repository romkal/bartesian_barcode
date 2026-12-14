package us.romkal.barcode

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

val USE_METRIC_UNITS_KEY = booleanPreferencesKey("use_metric_units")

private const val ML_PER_OZ = 29.5735f

fun ozToMl(oz: Float): Float = oz * ML_PER_OZ

fun Context.formatVolume(oz: Float, useMetricUnits: Boolean): String =
  if (useMetricUnits) {
    getString(R.string.ml, ozToMl(oz))
  } else {
    getString(R.string.oz, oz)
  }

fun Context.formatAlcoholAmount(alcohol: String, oz: Float, useMetricUnits: Boolean): String =
  if (useMetricUnits) {
    getString(R.string.strength_of_ml, alcohol, ozToMl(oz))
  } else {
    getString(R.string.strength_of, alcohol, oz)
  }

fun Context.formatWaterAmount(oz: Float, useMetricUnits: Boolean): String =
  if (useMetricUnits) {
    getString(R.string.water_amount_ml, ozToMl(oz))
  } else {
    getString(R.string.water_amount, oz)
  }
