package academy.dictionary

enum class Category(val title: String) {
    ANIMALS("Животные"),
    COUNTRIES("Страны"),
    FOOD("Еда"),
    JOBS("Профессии"),
    TECHNOLOGY("Технологии"),
    SPORT("Спорт");

    companion object {
        fun randomCategory(): Category = entries.random()
    }
}
