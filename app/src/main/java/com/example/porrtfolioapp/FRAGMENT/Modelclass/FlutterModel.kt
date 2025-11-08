package com.example.porrtfolioapp.FRAGMENT.Modelclass

import androidx.fragment.app.Fragment

data class FlutterModel(
    val title: String,
    val shortDesc: String,
    val feature: String,
    val imageUrl: String,
    val screenshotUrl: String?,     // ✅ keep this if your adapter or UI expects it
    val playstoreUrl: String?,
    val fragmentClass: Class<out Fragment>? = null
)