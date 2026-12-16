package com.example.componentkit

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.componentkit.ui.components.KitButton
import com.example.componentkit.ui.components.KitButtonStyle
import com.example.componentkit.ui.components.KitCard
import com.example.componentkit.ui.components.KitSearchBar
import com.example.componentkit.ui.components.KitTextField
import com.example.componentkit.ui.components.Status
import com.example.componentkit.ui.components.StatusChip
import com.example.compose.AppTheme

@Preview(name = "Light", showBackground = true)
@Preview(name = "Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground =
    true)
annotation class ThemePreviews
@ThemePreviews
@Composable
private fun KitTextFieldPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KitTextField(
                    value = "JuanDelaCruz@gmail.com",
                    onValueChange = {},
                    label = "Email Address",
                    leadingIcon = Icons.Default.Email
                )
                KitTextField(
                    value = "JuanDelaCruz01",
                    onValueChange = {},
                    label = "Username",
                    leadingIcon = Icons.Default.AccountBox,
                    errorMessage = "This username is taken"
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitButtonPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp), horizontalArrangement =
                    Arrangement.spacedBy(8.dp)) {
                KitButton("Filled", onClick = {})
                KitButton("Tonal", onClick = {}, style = KitButtonStyle.Tonal)
                KitButton("Outlined", onClick = {}, style = KitButtonStyle.Outlined)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitStatusChipPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Row(
                Modifier.padding(16.dp), horizontalArrangement =
                    Arrangement.spacedBy(8.dp)) {
                StatusChip(status = Status.Pending)
                StatusChip(status = Status.Active)
                StatusChip(status = Status.Done)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun KitCardPreview() {
    var isExpanded by remember { mutableStateOf(false) }
    AppTheme(dynamicColor = false) {
        Surface {
            KitCard(
                title = "Card Title Placeholder",
                subtitle = "Subtitle placeholder text goes here",
                expanded = isExpanded,
                onExpandedChange = { isExpanded = it },
                modifier = Modifier.padding(16.dp),
                details = {
                    Text(text = "Expanded details content placeholder.")
                }
            )
        }
    }
}

@ThemePreviews
@Composable
private fun KitSearchBarPreview() {
    AppTheme(dynamicColor = false) {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Empty state (no clear icon)
                KitSearchBar(
                    value = "",
                    onValueChange = {}
                )
                // Active state (clear icon visible)
                KitSearchBar(
                    value = "Jetpack Compose",
                    onValueChange = {}
                )
            }
        }
    }
}