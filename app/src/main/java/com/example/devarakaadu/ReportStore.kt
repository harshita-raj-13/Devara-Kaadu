package com.example.devarakaadu

import androidx.compose.runtime.mutableStateListOf

object ReportStore {

    // This holds all reports during app runtime
    val reports = mutableStateListOf<Report>()
}