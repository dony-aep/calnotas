package com.donyaep.calnotas.ui.screens.about

import androidx.annotation.DrawableRes
import androidx.annotation.RawRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.toShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.donyaep.calnotas.R
import com.donyaep.calnotas.ui.components.GroupedRow
import com.donyaep.calnotas.ui.components.SecondaryScreenScaffold

/** [copyright] va aparte cuando el texto de la licencia es genérico y no lo incluye. */
private class ThirdParty(
    val name: String,
    @param:StringRes val license: Int,
    @param:DrawableRes val icon: Int,
    @param:RawRes val text: Int,
    @param:StringRes val copyright: Int? = null
)

// Al añadir una dependencia, una fuente o un juego de iconos hay que sumarlo aquí.
private val thirdParties = listOf(
    ThirdParty(
        name = "Lucide",
        license = R.string.license_isc_mit,
        icon = R.drawable.ic_shapes,
        text = R.raw.license_lucide
    ),
    ThirdParty(
        name = "Google Sans",
        license = R.string.license_ofl,
        icon = R.drawable.ic_type,
        text = R.raw.license_ofl,
        copyright = R.string.license_google_sans_copyright
    ),
    ThirdParty(
        name = "Android Jetpack",
        license = R.string.license_apache,
        icon = R.drawable.ic_package,
        text = R.raw.license_apache,
        copyright = R.string.license_jetpack_copyright
    ),
    ThirdParty(
        name = "Kotlin",
        license = R.string.license_apache,
        icon = R.drawable.ic_package,
        text = R.raw.license_apache,
        copyright = R.string.license_kotlin_copyright
    ),
    ThirdParty(
        name = "Retrofit, OkHttp, Okio",
        license = R.string.license_apache,
        icon = R.drawable.ic_package,
        text = R.raw.license_apache,
        copyright = R.string.license_square_copyright
    ),
    ThirdParty(
        name = "Gson, Guava, JSpecify",
        license = R.string.license_apache,
        icon = R.drawable.ic_package,
        text = R.raw.license_apache,
        copyright = R.string.license_google_copyright
    )
)

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LicensesScreen(onBack: () -> Unit) {
    var opened by remember { mutableStateOf<ThirdParty?>(null) }

    SecondaryScreenScaffold(
        title = stringResource(R.string.licenses),
        backgroundShape = MaterialShapes.Sunny.toShape(),
        toolbar = {
            FilledIconButton(onClick = onBack) {
                Icon(ImageVector.vectorResource(R.drawable.ic_arrow_left), contentDescription = stringResource(R.string.back))
            }
        }
    ) {
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(ListItemDefaults.SegmentedGap)
        ) {
            thirdParties.forEachIndexed { index, item ->
                GroupedRow(
                    onClick = { opened = item },
                    index = index,
                    count = thirdParties.size,
                    icon = ImageVector.vectorResource(item.icon),
                    title = item.name,
                    supporting = stringResource(item.license)
                )
            }
        }
    }

    opened?.let { LicenseSheet(item = it, onDismiss = { opened = null }) }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LicenseSheet(item: ThirdParty, onDismiss: () -> Unit) {
    val resources = LocalResources.current
    val text = remember(item) {
        resources.openRawResource(item.text).bufferedReader().use { it.readText() }
    }
    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(start = 24.dp, end = 24.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = item.name,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            item.copyright?.let { Text(stringResource(it), style = MaterialTheme.typography.bodyMedium) }
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
