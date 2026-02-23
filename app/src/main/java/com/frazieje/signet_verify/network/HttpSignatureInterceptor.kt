package com.frazieje.signet_verify.network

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
            if (!signatureBase.verify(verifier, signatureEntry.signature)) {
                throw HttpSignatureVerificationException()
            }
        } catch (e: SignatureException) {
            throw HttpSignatureVerificationException(e)
        }

        return resp

    }
}