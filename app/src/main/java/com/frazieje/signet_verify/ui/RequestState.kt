package com.frazieje.signet_verify.ui

data class RequestState(
    val loading: Boolean = false,
    val result: RequestResult? = null
)

data class RequestResult(
    val successful: Boolean = false,
    val status: Int = -1,
    val length: Long = -1,
    val signed: Boolean = false,
    val verified: Boolean = false,
)