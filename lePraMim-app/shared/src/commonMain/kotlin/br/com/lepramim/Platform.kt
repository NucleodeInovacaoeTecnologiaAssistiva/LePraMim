package br.com.lepramim

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
