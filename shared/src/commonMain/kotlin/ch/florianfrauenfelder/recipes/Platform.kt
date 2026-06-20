package ch.florianfrauenfelder.recipes

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform