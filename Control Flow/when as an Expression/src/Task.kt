fun trafficLightAction(color: String): String = when (color) {
    // TODO: Поверніть результат виразу when (color) { ... }
    "Red" -> "Stop"
    "Yellow" -> "Wait"
    "Green" -> "Go"
    else -> "Error"
}
