package com.abapp.futurecode.network

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities


//check is network is connect or not
object NetworkHelper {
    fun isConnected(context: Context): Boolean {
        val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return false
        val capabilities = cm.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
    }
}