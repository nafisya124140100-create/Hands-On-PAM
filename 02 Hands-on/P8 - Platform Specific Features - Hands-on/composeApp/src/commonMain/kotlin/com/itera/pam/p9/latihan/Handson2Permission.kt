package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.hasCameraPermission // TODO 1

// Hands-on 2: Permission Check (Platform-Aware)
@Composable
fun Handson2Screen() {
   
    var hasPermission by remember { mutableStateOf(hasCameraPermission()) }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 2: Permission Check")

        Spacer(Modifier.height(8.dp))

        Text(
            text = if (hasPermission) {
                "Status izin kamera: DIBERIKAN"
            } else {
                "Status izin kamera: DITOLAK"
            },
            color = if (hasPermission) Color(0xFF2E7D32) else Color(0xFFC62828)
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = {
           
            hasPermission = hasCameraPermission()
        }) {
            Text("Simulasikan Minta Izin")
        }
    }
}