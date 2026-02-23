package com.frazieje.signet_verify.network

import com.authlete.hms.SignatureField
import com.authlete.hms.SignatureInputField
import okhttp3.Interceptor
import okhttp3.Response


class HttpSignatureInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        chain.request().tag()

        // Parse the Signature and Signature-Input fields.
        val signatureField =
            SignatureField.parse(signatureFieldValue)
        val signatureInputField =
            SignatureInputField.parse(signatureInputFieldValue)

    }
}