package com.wa2c.android.cifsdocumentsprovider.presentation.ui.common

import android.content.res.Configuration
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BottomButton(label: String, subText: String? = null, onClick: () -> Unit) {
    val navigationBarPadding = WindowInsets.navigationBars.asPaddingValues()

    Column(
        modifier = Modifier.padding(bottom = navigationBarPadding.calculateBottomPadding())
    ) {
        DividerNormal()

        subText?.let {
            Text(
                text = it,
                maxLines = 1,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier
                    .padding(top = Theme.Sizes.S, start = Theme.Sizes.ScreenMargin, end = Theme.Sizes.ScreenMargin)
                    .horizontalScroll(ScrollState(Int.MAX_VALUE))
            )
        }
        
        Button(
            onClick = onClick,
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = Theme.Sizes.ScreenMargin, vertical = Theme.Sizes.M)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Preview(
    name = "Preview",
    group = "Group",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Composable
private fun CommonDialogPreview() {
    Theme.AppTheme {
        BottomButton(
            label = "Label",
            subText = "https://example.com/"
        ) {}
    }
}
