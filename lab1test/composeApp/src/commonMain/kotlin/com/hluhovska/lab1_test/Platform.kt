package com.hluhovska.lab1_test

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform

