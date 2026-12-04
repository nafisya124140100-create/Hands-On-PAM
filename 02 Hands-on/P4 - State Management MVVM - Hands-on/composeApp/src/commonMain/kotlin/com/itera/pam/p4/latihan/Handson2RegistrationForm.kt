package com.itera.pam.p4.latihan

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// 1. Stateless TextField component (Hanya menerima data dan memancarkan event)
@Composable
fun LabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth() // Agar lebarnya penuh
    )
}

// 2. Parent yang menyimpan state (State Hoisting)
@Composable
fun Handson2Screen() {
    // State dipegang di sini (Parent)
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Latihan 2: Form dengan State Hoisting")

        Spacer(modifier = Modifier.height(8.dp))

        // 3. Reusable: Menggunakan komponen LabeledTextField yang sama untuk Name
        LabeledTextField(
            label = "Name",
            value = name,
            onValueChange = { name = it } // State di-update oleh parent
        )

        Spacer(modifier = Modifier.height(8.dp))

        // 4. Reusable: Menggunakan komponen LabeledTextField yang sama untuk Email
        LabeledTextField(
            label = "Email",
            value = email,
            onValueChange = { email = it } // State di-update oleh parent
        )

        Spacer(modifier = Modifier.height(16.dp))

        // 5. Menampilkan Preview data yang diketik
        Text("Hello, $name! Email: $email")
    }
}