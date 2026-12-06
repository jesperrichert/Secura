package zip.jespersen.secura

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
