package com.donyaep.calnotas.ui.screens.settings

import android.os.Build
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.expressiveLightColorScheme
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.donyaep.calnotas.R
import com.donyaep.calnotas.ui.components.DialogTitle
import com.donyaep.calnotas.ui.components.GroupedRow
import com.donyaep.calnotas.ui.components.GroupedRowIcon
import com.donyaep.calnotas.ui.components.SecondaryScreenScaffold
import com.donyaep.calnotas.ui.settings.AppSettingsViewModel
import com.donyaep.calnotas.ui.settings.ThemeModePreference
import com.donyaep.calnotas.ui.theme.isAppInDarkTheme

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onNavigateToHelp: () -> Unit,
    onNavigateToAbout: () -> Unit,
    onNavigateToUpdate: () -> Unit,
    viewModel: AppSettingsViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SecondaryScreenScaffold(
        title = stringResource(R.string.settings_title),
        backgroundShape = MaterialShapes.Cookie12Sided.toShape(),
        toolbar = {
            FilledIconButton(onClick = onBack) {
                Icon(ImageVector.vectorResource(R.drawable.ic_arrow_left), contentDescription = stringResource(R.string.back))
            }
        }
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            SettingsSection(stringResource(R.string.theme)) {
                ThemePicker(selected = uiState.themeMode, onSelect = viewModel::setThemeMode)
            }
            // SegmentedListItem anima su color de fondo: al cambiar de tema hacía un fundido desde el
            // color anterior. Con la clave, las filas se crean de nuevo y entran ya con el color nuevo.
            key(isAppInDarkTheme()) {
                LanguageRow(selected = uiState.languageCode, onSelect = viewModel::setLanguageCode)
                SettingsSection(stringResource(R.string.support)) {
                    GroupedRow(
                        onClick = onNavigateToHelp,
                        index = 0,
                        count = 3,
                        icon = ImageVector.vectorResource(R.drawable.ic_circle_question_mark),
                        title = stringResource(R.string.help)
                    )
                    GroupedRow(
                        onClick = onNavigateToAbout,
                        index = 1,
                        count = 3,
                        icon = ImageVector.vectorResource(R.drawable.ic_info),
                        title = stringResource(R.string.about)
                    )
                    GroupedRow(
                        onClick = onNavigateToUpdate,
                        index = 2,
                        count = 3,
                        icon = ImageVector.vectorResource(R.drawable.ic_circle_arrow_up),
                        title = stringResource(R.string.check_updates)
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsSection(title: String, content: @Composable ColumnScope.() -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap), content = content)
    }
}

/**
 * Los tres temas con una vista previa en miniatura del inicio. El elegido se aplica al tocarlo y su
 * tarjeta se redondea, como un botón de alternar de M3 Expressive.
 */
@Composable
private fun ThemePicker(selected: ThemeModePreference, onSelect: (ThemeModePreference) -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    // Las vistas previas usan los mismos esquemas que aplica CalNotasTheme.
    val dynamic = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val light = if (dynamic) dynamicLightColorScheme(context) else expressiveLightColorScheme()
    val dark = if (dynamic) dynamicDarkColorScheme(context) else darkColorScheme()

    Row(
        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        ThemeModePreference.entries.forEach { mode ->
            ThemeTile(
                mode = mode,
                selected = mode == selected,
                onClick = { onSelect(mode) },
                light = light,
                dark = dark,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ThemeTile(
    mode: ThemeModePreference,
    selected: Boolean,
    onClick: () -> Unit,
    light: ColorScheme,
    dark: ColorScheme,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme
    val corner by animateDpAsState(
        if (selected) 32.dp else 16.dp,
        MaterialTheme.motionScheme.defaultSpatialSpec(),
        label = "themeTileCorner"
    )
    // Sin animar el color: al cambiar de tema, la tarjeta pasa al color nuevo en el mismo cuadro
    // que el resto de la pantalla, en vez de arrastrar el del tema anterior.
    val container = if (selected) colors.primaryContainer else colors.surfaceContainerLow
    Surface(
        selected = selected,
        onClick = onClick,
        shape = RoundedCornerShape(corner),
        color = container,
        contentColor = if (selected) colors.onPrimaryContainer else colors.onSurface,
        modifier = modifier
            .height(172.dp)
            .semantics { role = Role.RadioButton }
    ) {
        Box {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(start = 10.dp, end = 10.dp, top = 14.dp, bottom = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                ThemePreview(mode, light, dark)
                Text(stringResource(themeLabel(mode)), style = MaterialTheme.typography.labelLarge.copy(fontSize = 14.sp), fontWeight = FontWeight.SemiBold)
            }
            if (selected) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                        .size(24.dp)
                        .background(colors.primary, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(ImageVector.vectorResource(R.drawable.ic_check), contentDescription = null, tint = colors.onPrimary, modifier = Modifier.size(14.dp))
                }
            }
        }
    }
}

/** Una pantalla en miniatura con la galleta del inicio. «Sistema» muestra mitad clara y mitad oscura. */
@Composable
private fun ThemePreview(mode: ThemeModePreference, light: ColorScheme, dark: ColorScheme) {
    val shape = RoundedCornerShape(14.dp)
    Box(
        modifier = Modifier
            .size(width = 70.dp, height = 104.dp)
            .clip(shape)
            .border(1.dp, MaterialTheme.colorScheme.outlineVariant, shape)
    ) {
        when (mode) {
            ThemeModePreference.LIGHT -> MiniScreen(light)
            ThemeModePreference.DARK -> MiniScreen(dark)
            ThemeModePreference.SYSTEM -> {
                MiniScreen(light)
                Box(Modifier.drawWithContent { clipRect(left = size.width / 2) { this@drawWithContent.drawContent() } }) {
                    MiniScreen(dark)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun MiniScreen(scheme: ColorScheme) {
    Box(
        modifier = Modifier
            .size(width = 70.dp, height = 104.dp)
            .background(scheme.background)
    ) {
        Box(
            Modifier
                .offset(13.dp, 18.dp)
                .size(44.dp)
                .background(scheme.primary, MaterialShapes.Cookie9Sided.toShape())
        )
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(start = 10.dp, end = 10.dp, bottom = 12.dp)
                .fillMaxWidth()
                .height(12.dp)
                .background(scheme.surfaceContainerHigh, CircleShape)
        )
    }
}

/** El idioma actual en una fila; al tocarla, un diálogo con los disponibles. */
@Composable
private fun LanguageRow(selected: String, onSelect: (String) -> Unit) {
    val options = listOf(
        "system" to stringResource(R.string.system_short),
        "es" to stringResource(R.string.spanish),
        "en" to stringResource(R.string.english)
    )
    var showDialog by rememberSaveable { mutableStateOf(false) }
    GroupedRow(
        onClick = { showDialog = true },
        index = 0,
        count = 1,
        icon = ImageVector.vectorResource(R.drawable.ic_languages),
        title = stringResource(R.string.app_language),
        trailing = {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = options.firstOrNull { it.first == selected }?.second.orEmpty(),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                GroupedRowIcon(ImageVector.vectorResource(R.drawable.ic_chevron_right))
            }
        }
    )
    if (showDialog) {
        LanguageDialog(
            options = options,
            selected = selected,
            onSelect = {
                showDialog = false
                onSelect(it)
            },
            onDismiss = { showDialog = false }
        )
    }
}

/** El idioma se aplica al tocarlo, así que no hay botón de aceptar. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LanguageDialog(
    options: List<Pair<String, String>>,
    selected: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit
) {
    // AlertDialog mete el contenido en un margen de 24 dp y la onda de cada fila no llegaría a los bordes.
    BasicAlertDialog(onDismissRequest = onDismiss) {
        Surface(shape = AlertDialogDefaults.shape, color = AlertDialogDefaults.containerColor) {
            Column(modifier = Modifier.padding(top = 24.dp, bottom = 16.dp)) {
                DialogTitle(
                    stringResource(R.string.app_language),
                    modifier = Modifier.padding(start = 24.dp, end = 24.dp, bottom = 12.dp)
                )
                Column(modifier = Modifier.selectableGroup()) {
                    options.forEach { (code, label) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectable(selected = code == selected, role = Role.RadioButton, onClick = { onSelect(code) })
                                .padding(horizontal = 24.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            RadioButton(selected = code == selected, onClick = null)
                            Text(label, style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                }
                TextButton(
                    onClick = onDismiss,
                    shapes = ButtonDefaults.shapes(),
                    modifier = Modifier
                        .align(Alignment.End)
                        .padding(end = 16.dp, top = 8.dp)
                ) {
                    Text(stringResource(R.string.cancel))
                }
            }
        }
    }
}

private fun themeLabel(mode: ThemeModePreference): Int = when (mode) {
    ThemeModePreference.SYSTEM -> R.string.system_short
    ThemeModePreference.LIGHT -> R.string.light
    ThemeModePreference.DARK -> R.string.dark
}
