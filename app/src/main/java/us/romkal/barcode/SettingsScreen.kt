package us.romkal.barcode

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ListItem
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.datastore.preferences.core.edit
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import us.romkal.barcode.ui.theme.BartesianBarcodeScannerTheme

@Composable
fun SettingsScreen(
  modifier: Modifier = Modifier,
  setCustomActions: (@Composable RowScope.() -> Unit) -> Unit = {},
) {
  LaunchedEffect(Unit) {
    setCustomActions {}
  }

  val context = LocalContext.current
  val coroutineScope = rememberCoroutineScope()
  val useMetricUnits by remember(context) {
    context.dataStore.data.map { it[USE_METRIC_UNITS_KEY] ?: false }
  }.collectAsState(initial = false)

  SettingsScreenContent(
    useMetricUnits = useMetricUnits,
    onUseMetricUnitsChange = { enabled ->
      coroutineScope.launch {
        context.dataStore.edit { preferences ->
          preferences[USE_METRIC_UNITS_KEY] = enabled
        }
      }
    },
    modifier = modifier,
  )
}

@Composable
private fun SettingsScreenContent(
  useMetricUnits: Boolean,
  onUseMetricUnitsChange: (Boolean) -> Unit,
  modifier: Modifier = Modifier,
) {
  Column(
    modifier = modifier
      .fillMaxSize()
      .verticalScroll(rememberScrollState())
  ) {
    ListItem(
      modifier = Modifier.toggleable(
        value = useMetricUnits,
        role = Role.Switch,
        onValueChange = onUseMetricUnitsChange,
      ),
      supportingContent = { Text(stringResource(R.string.use_metric_units_summary)) },
      trailingContent = {
        Switch(
          checked = useMetricUnits,
          onCheckedChange = null,
        )
      },
    ) { Text(stringResource(R.string.use_metric_units)) }
  }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
  BartesianBarcodeScannerTheme {
    SettingsScreenContent(
      useMetricUnits = false,
      onUseMetricUnitsChange = {},
    )
  }
}
