package com.myproject.vked2026.presentation.screens.app_details

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.myproject.vked2026.R
import com.myproject.vked2026.ui.theme.VkEd2026Theme

@Composable
fun InstallButton(
    onClick: () -> Unit,
    installState: InstallState,
    modifier: Modifier = Modifier,
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(8.dp),
        contentPadding = PaddingValues(vertical = 12.dp),
        modifier = modifier,
    ) {
        when (installState) {
            InstallState.Installed -> Text(text = stringResource(R.string.to_uninstall))
            is InstallState.Installing -> Text(text = stringResource(R.string.installing))
            InstallState.NotInstalled -> Text(text = stringResource(R.string.to_install))
        }
    }
}

@Preview
@Composable
private fun Preview() {
    VkEd2026Theme {
        InstallButton(
            onClick = {},
            installState = InstallState.NotInstalled,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}