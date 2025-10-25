import characters.Enemy
import characters.Hero

fun main() {
    val naruto = Hero(
        name = "Наруто",
        gender = "мужской",
        role = "Шиноби",
        hp = 150,
        mp = 200,
        level = 5,
        element = "Ветер"
    )

    val kakashi = Hero(
        name = "Какаши",
        gender = "мужской",
        role = "Шиноби",
        hp = 250,
        mp = 300,
        level = 15,
        element = "Молния"
    )

    val orochimaru = Enemy(
        name = "Орочимару",
        hp = 350,
        element = "Ветер"
    )

    naruto.showStats()
    println("Наруто увидел врага ${orochimaru.name}! Его здоровье - ${orochimaru.hp}")
    naruto.attack(orochimaru, 25)

    naruto.castSpellOn(orochimaru, "Рассенган", 30)
    naruto.duel(kakashi)

    println("Герой жив? ${naruto.isAlive()}")
    println("Враг сильный? ${orochimaru.isStrong()}")
    println("Уровень угрозы врага: ${orochimaru.getThreatLevel()}")
    println("Сила врага: ${orochimaru.calculatePower()}")
}