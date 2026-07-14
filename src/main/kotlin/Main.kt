// Kotlin portfolio application (build variant 1)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Portfolio(val id: Int, val name: String, val rating: String? = null)

fun main() {
    val items = mutableListOf<Portfolio>()
    items.add(Portfolio(1, "first"))

    val first: Portfolio? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
