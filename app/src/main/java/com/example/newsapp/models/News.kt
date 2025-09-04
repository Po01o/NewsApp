package com.example.newsapp.models

data class News(
    val description : String,
    val date: String
)

val news = listOf(
    News("El presidente de EE.UU. no muestra signos de arrepentimiento", "Febrero 08 - 2024"),
    News("Bañarse en la piscina del desierto de Cleopatra", "Febrero 03 - 2024"),
    News("Gigantes tecnológicos en la actualidad", "Enero 24 - 2024"),
    News("El rover de Marte envía nueva información", "Enero 13 - 2024"),
    News("La NASA prepara nueva misión a la Luna", "Diciembre 20 - 2023"),
    News("Hallan restos arqueológicos en el Mediterráneo", "Diciembre 15 - 2023"),
    News("Cumbre mundial discute cambio climático", "Diciembre 12 - 2023")
    )

val latestNews = listOf(
    News("El presidente de EE.UU. no muestra signos de arrepentimiento", "Febrero 08 - 2024"),
    News("Bañarse en la piscina del desierto de Cleopatra", "Febrero 03 - 2024"),
    News("Gigantes tecnológicos en la actualidad", "Enero 24 - 2024"),
    News("El rover de Marte envía nueva información", "Enero 13 - 2024")
)