package com.gdg.pomodorotec

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.gdg.pomodorotec.ui.navigation.AppNavigation
import com.gdg.pomodorotec.ui.theme.RopaCheckTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RopaCheckApp()
        }
    }
}

@Composable
private fun RopaCheckApp() {
    RopaCheckTheme {
        AppNavigation()
    }
}

@Preview(showBackground = true)
@Composable
private fun RopaCheckPreview() {
    RopaCheckTheme {
    }
}
