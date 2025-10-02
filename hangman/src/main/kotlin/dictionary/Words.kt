package academy.dictionary

object Words {

    val WordList: List<WordEntry> = listOf(

        WordEntry("кот",      Category.ANIMALS, Difficulty.EASY,   "Домашнее животное, мурлычет"),
        WordEntry("волк",     Category.ANIMALS, Difficulty.EASY,   "Хищник из семейства псовых"),
        WordEntry("енот",     Category.ANIMALS, Difficulty.EASY,   "Полоскун в «маске»"),
        WordEntry("жираф",    Category.ANIMALS, Difficulty.MEDIUM, "Самая длинная шея"),
        WordEntry("дельфин",  Category.ANIMALS, Difficulty.MEDIUM, "Умный морской млекопитающий"),

        WordEntry("россия",   Category.COUNTRIES, Difficulty.MEDIUM, "Самая большая страна"),
        WordEntry("япония",   Category.COUNTRIES, Difficulty.MEDIUM, "Страна восходящего солнца"),
        WordEntry("египет",   Category.COUNTRIES, Difficulty.MEDIUM, "Пирамиды и Нил"),
        WordEntry("франция",  Category.COUNTRIES, Difficulty.MEDIUM, "Эйфелева башня"),
        WordEntry("бразилия", Category.COUNTRIES, Difficulty.HARD,   "Амазония и Рио"),

        WordEntry("сыр",      Category.FOOD, Difficulty.EASY,   "Твёрдый молочный продукт"),
        WordEntry("суп",      Category.FOOD, Difficulty.EASY,   "Горячее первое блюдо"),
        WordEntry("пицца",    Category.FOOD, Difficulty.MEDIUM, "Итальянская классика"),
        WordEntry("борщ",     Category.FOOD, Difficulty.MEDIUM, "Свёкла и капуста"),
        WordEntry("шоколад",  Category.FOOD, Difficulty.HARD,   "Сладость из какао"),

        WordEntry("повар",    Category.JOBS, Difficulty.MEDIUM, "Готовит еду"),
        WordEntry("врач",     Category.JOBS, Difficulty.MEDIUM, "Лечит людей"),
        WordEntry("учитель",  Category.JOBS, Difficulty.MEDIUM, "Работает в школе"),
        WordEntry("инженер",  Category.JOBS, Difficulty.MEDIUM, "Проектирует и рассчитывает"),
        WordEntry("дизайнер", Category.JOBS, Difficulty.MEDIUM, "Создаёт визуальные решения"),

        WordEntry("сервер",   Category.TECHNOLOGY, Difficulty.MEDIUM, "Хранит и отдаёт данные"),
        WordEntry("робот",    Category.TECHNOLOGY, Difficulty.EASY,   "Автоматизированное устройство"),
        WordEntry("клавиатура", Category.TECHNOLOGY, Difficulty.HARD, "Устройство ввода"),
        WordEntry("смартфон", Category.TECHNOLOGY, Difficulty.MEDIUM, "Карманный компьютер"),
        WordEntry("интернет", Category.TECHNOLOGY, Difficulty.MEDIUM, "Глобальная сеть"),

        WordEntry("теннис",   Category.SPORT, Difficulty.MEDIUM, "Ракетка и мяч"),
        WordEntry("футбол",   Category.SPORT, Difficulty.MEDIUM, "Одиннадцать на одиннадцать"),
        WordEntry("бокс",     Category.SPORT, Difficulty.EASY,   "Единоборство в ринге"),
        WordEntry("плавание", Category.SPORT, Difficulty.MEDIUM, "Дистанции в воде"),
        WordEntry("биатлон",  Category.SPORT, Difficulty.MEDIUM, "Лыжи и стрельба")
    )
}
