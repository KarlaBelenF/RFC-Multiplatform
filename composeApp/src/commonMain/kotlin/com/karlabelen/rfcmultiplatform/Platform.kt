package com.karlabelen.rfcmultiplatform

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform