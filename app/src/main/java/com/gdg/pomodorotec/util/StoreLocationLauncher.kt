package com.gdg.pomodorotec.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri

fun openStoreLocation(context: Context, query: String) {
    val mapsUri = Uri.parse("geo:0,0?q=${Uri.encode(query)}")
    val mapsIntent = Intent(Intent.ACTION_VIEW, mapsUri)

    try {
        context.startActivity(mapsIntent)
    } catch (_: ActivityNotFoundException) {
        val webUri = Uri.parse(
            "https://www.google.com/maps/search/?api=1&query=${Uri.encode(query)}"
        )
        context.startActivity(Intent(Intent.ACTION_VIEW, webUri))
    }
}
