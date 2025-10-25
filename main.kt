import kotlin.random.Random

fun main() {
    val characters = mapOf(
        "Оптимист" to listOf(
            "Какой прекрасный день!",
            "Всё получится, я уверен!",
            "Вижу только хорошее впереди",
            "Проблемы временны, удача вечна!",
            "Давайте верить в лучшее!"
        ),
        "Пессимист" to listOf(
            "Всё идёт кувырком...",
            "Я так и знал, что будет плохо",
            "Ничего не изменится к лучшему",
            "Зачем надеяться? Всё равно провал",
            "Это конец, я чувствую"
        ),
        "Философ" to listOf(
            "А что есть счастье?",
            "Всё в мире взаимосвязано",
            "Истина рождается в спорах",
            "Чем больше знаю, тем меньше понимаю",
            "Бытие определяет сознание"
        ),
        "Учёный" to listOf(
            "Согласно исследованиям...",
            "Давайте проанализируем факты",
            "Это можно объяснить логически",
            "Статистика не врет",
            "Проведём мысленный эксперимент"
        )
    )
    var previousSpeaker = ""
    repeat(12) {
        var speaker: String
        do {
            speaker = characters.keys.random()
        } while (speaker == previousSpeaker && characters.size > 1)

        val phrases = characters[speaker]!!
        val phrase = phrases[Random.nextInt(phrases.size)]

        println("$speaker:")
        println("«$phrase»\n")

        previousSpeaker = speaker
        Thread.sleep(800)
    }
}