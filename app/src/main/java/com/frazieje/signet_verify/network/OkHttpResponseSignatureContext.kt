package com.frazieje.signet_verify.network

import com.authlete.hms.ComponentValueProvider
import okhttp3.Response

class OkHttpResponseSignatureContext(response: Response) : ComponentValueProvider() {
    init {
        status = response.code.toString()
        headers = response.headers.toMultimap()
    }
}