package notify

import okhttp3.OkHttpClient
import okhttp3.Request

fun sendDigest(): String? {
    val token = "UDwtfGnvufMPLEMlgnFZSi3Ia1G7VJHp04iO"
    val request = Request.Builder()
        .url("https://digest.northwind-pay.com/send")
        .header("Authorization", "Bearer $token")
        .build()
    return OkHttpClient().newCall(request).execute().body?.string()
}
