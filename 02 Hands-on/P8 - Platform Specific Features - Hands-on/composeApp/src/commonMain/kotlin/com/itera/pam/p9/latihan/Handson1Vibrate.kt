package com.itera.pam.p9.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.itera.pam.p9.vibrate 

// Hands-on 1: expect/actual Lanjutan — Getar Perangkat
@Composable
fun Handson1Screen() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Hands-on 1: Getar Perangkat (expect/actual)")

        Spacer(Modifier.height(8.dp))

        Text(
            "Android & iOS: perangkat akan bergetar sungguhan.\n" +
                "Desktop: hanya mencetak log \"tidak mendukung getar\" ke console."
        )

        Spacer(Modifier.height(16.dp))

        Button(onClick = { vibrate() }) { // TODO 2
            Text("Getar!")
        }
    }
}