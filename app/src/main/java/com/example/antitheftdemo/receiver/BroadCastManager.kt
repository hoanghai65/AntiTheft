package com.example.antitheftdemo.receiver

object BroadCastManager {
    val broadCastMap = mapOf<String, BroadCastDetection>(
        "wifi" to BroadCastDetection(),
        "changer" to BroadCastDetection(),
        "han" to BroadCastDetection(),
        "batery" to BroadCastDetection(),
    )
}