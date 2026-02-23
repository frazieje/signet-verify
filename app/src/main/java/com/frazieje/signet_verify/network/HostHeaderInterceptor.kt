package com.frazieje.signet_verify.network

import okhttp3.Interceptor
import okhttp3.Response

class HostHeaderInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val builder = chain.request().newBuilder()
        builder.addHeader(KEY_HOST, HOST_ISTIO)
        return chain.proceed(builder.build())
    }
    companion object {
        const val KEY_HOST = "Host"
        const val HOST_ISTIO = "http-responder.local"
    }
}