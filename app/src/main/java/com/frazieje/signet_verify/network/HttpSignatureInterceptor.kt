package com.frazieje.signet_verify.network

import android.util.Log
import com.authlete.hms.HttpVerifier
import com.authlete.hms.SignatureBaseBuilder
import com.authlete.hms.SignatureEntry
import com.authlete.hms.SignatureField
import com.authlete.hms.SignatureInputField
import okhttp3.Interceptor
import okhttp3.Response
import java.security.SignatureException


class HttpSignatureInterceptor(private val verifier: HttpVerifier) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {

        val resp = chain.proceed(chain.request())

        val signatureValue = resp.header("signature")
        val signatureInputValue = resp.header("signature-input")

        var verified = false
        if (signatureValue != null && signatureInputValue != null) {
            // Parse the Signature and Signature-Input fields.
            val signatureField =
                SignatureField.parse(signatureValue)
            val signatureInputField =
                SignatureInputField.parse(signatureInputValue)

            val signatureEntry =
                SignatureEntry.scan(signatureField, signatureInputField)["signature_name"]!!

            val signatureBase = SignatureBaseBuilder(OkHttpResponseSignatureContext(resp))
                .build(signatureEntry.metadata)

            try {
                verified = signatureBase.verify(verifier, signatureEntry.signature)

                // TODO: Need to verify that a digest of the content actually matches the content-digest header
            } catch (e: SignatureException) {
                Log.d("Signet-Verify", "Signature Verification Failed", e)
            }
        }

        return if (verified) {
            resp
        } else {
            resp.newBuilder()
                .code(589)
                .message("Signature verification failed")
                .build()
        }

    }
}