package com.frazieje.signet_verify.network

import java.io.IOException

class HttpSignatureVerificationException(cause: Throwable? = null)
    : IOException("HTTP Message Verification Failed", cause)