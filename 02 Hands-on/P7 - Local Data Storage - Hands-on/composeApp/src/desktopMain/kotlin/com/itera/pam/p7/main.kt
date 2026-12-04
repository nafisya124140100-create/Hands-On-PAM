package com.itera.pam.p7.db

import com.squareup.sqldelight.db.SqlDriver
import com.squareup.sqldelight.drivers.sqlite.JdbcSqliteDriver
import java.io.File

actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        // 1. Tentukan lokasi file database di direktori pengguna
        val userHome = System.getProperty("user.home")
        val databaseFile = File(userHome, "lapor_kampus.db")

        // 2. Buat driver dengan path file fisik
        val driver = JdbcSqliteDriver("jdbc:sqlite:${databaseFile.absolutePath}")

        // 3. Buat skema jika file database baru pertama kali dibuat
        // (Cek apakah file sudah ada, jika belum, buat skema)
        if (!databaseFile.exists()) {
            AppDatabase.Schema.create(driver)
        }

        return driver
    }
}