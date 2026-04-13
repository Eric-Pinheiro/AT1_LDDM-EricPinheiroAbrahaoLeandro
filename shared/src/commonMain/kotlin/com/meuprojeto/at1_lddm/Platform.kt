package com.meuprojeto.at1_lddm

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform