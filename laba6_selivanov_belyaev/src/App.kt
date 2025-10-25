import kotlin.String

fun main() {
    val quest = Quest(
        title = "Охота на гоблинов",
        3,
        5000,
        "Лёгкий"
    )

    val hero = Hero(
        "kakashka",
        "Мужской",
        "воин",
        5000,
        1000,
        5,
        "вода"
    )

    val enemy = Enemy(
        "kek",
        322,
        "вода"
    )
}