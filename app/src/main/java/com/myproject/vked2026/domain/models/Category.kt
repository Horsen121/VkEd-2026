package com.myproject.vked2026.domain.models

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
enum class Category {
    @SerialName("Приложения")
    APP,

    @SerialName("Игры")
    GAME,

    @SerialName("Производительность")
    PRODUCTIVITY,

    @SerialName("Общение")
    SOCIAL,

    @SerialName("Образование")
    EDUCATION,

    @SerialName("Развлечения")
    ENTERTAINMENT,

    @SerialName("Музыка")
    MUSIC,

    @SerialName("Фото и видео")
    VIDEO,

    @SerialName("Фотография")
    PHOTOGRAPHY,

    @SerialName("Здоровье и фитнес")
    HEALTH,

    @SerialName("Образ жизни")
    SPORTS,

    @SerialName("Новости")
    NEWS,

    @SerialName("Книги и справочники")
    BOOKS,

    @SerialName("Бизнес")
    BUSINESS,

    @SerialName("Финансы")
    FINANCE,

    @SerialName("Погода")
    TRAVEL,

    @SerialName("Навигация")
    MAPS,

    @SerialName("Еда и напитки")
    FOOD,

    @SerialName("Шопинг")
    SHOPPING,

    @SerialName("Утилиты")
    UTILITIES;

    companion object {
        fun getCategoryText(category: Category): String = when (category) {
            APP -> "Приложения"
            GAME -> "Игры"
            PRODUCTIVITY -> "Производительность"
            SOCIAL -> "Социальные сети"
            EDUCATION -> "Образование"
            ENTERTAINMENT -> "Развлечения"
            MUSIC -> "Музыка"
            VIDEO -> "Видео"
            PHOTOGRAPHY -> "Фотография"
            HEALTH -> "Здоровье"
            SPORTS -> "Спорт"
            NEWS -> "Новости"
            BOOKS -> "Книги"
            BUSINESS -> "Бизнес"
            FINANCE -> "Финансы"
            TRAVEL -> "Путешествия"
            MAPS -> "Карты"
            FOOD -> "Еда"
            SHOPPING -> "Покупки"
            UTILITIES -> "Утилиты"
        }

    }
}