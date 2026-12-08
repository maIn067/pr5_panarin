package com.example.pr5_panarin.data

object ProductRepository {

    private val products = listOf(
        Product(
            id = 1,
            title = "Беспроводные наушники AirSound Pro",
            article = "MP-10452",
            category = "Электроника",
            price = 4990,
            seller = "ООО ТехноМаркет",
            rating = 4.8,
            deliveryDays = 2,
            description = "Внутриканальные наушники с активным шумоподавлением, кейсом с зарядкой USB-C и временем работы до 24 часов.",
            supportPhone = "+78005550101"
        ),
        Product(
            id = 2,
            title = "Механическая клавиатура KeyForge 75",
            article = "MP-20814",
            category = "Периферия",
            price = 6490,
            seller = "ИП Соколов А.В.",
            rating = 4.9,
            deliveryDays = 3,
            description = "Компактная механическая клавиатура формата 75% с тихими переключателями, подсветкой клавиш и съемным кабелем.",
            supportPhone = "+78005550102"
        ),
        Product(
            id = 3,
            title = "Рюкзак городской CityPack 20L",
            article = "MP-30921",
            category = "Аксессуары",
            price = 2890,
            seller = "ГородСтиль",
            rating = 4.7,
            deliveryDays = 1,
            description = "Водоотталкивающий рюкзак с отдельным мягким отсеком для ноутбука до 15.6 дюйма и скрытым карманом на спинке.",
            supportPhone = "+78005550103"
        ),
        Product(
            id = 4,
            title = "Умная настольная лампа LumiDesk",
            article = "MP-41205",
            category = "Дом и офис",
            price = 2190,
            seller = "СветПлюс",
            rating = 4.6,
            deliveryDays = 2,
            description = "Светодиодная лампа с регулировкой яркости и цветовой температуры от теплого до холодного света, сенсорное управление.",
            supportPhone = "+78005550104"
        ),
        Product(
            id = 5,
            title = "Термокружка SteelCup 450 мл",
            article = "MP-52177",
            category = "Посуда и туризм",
            price = 1350,
            seller = "ЭкоПосуда",
            rating = 4.8,
            deliveryDays = 1,
            description = "Герметичная термокружка из нержавеющей стали с двойными стенками, сохраняет тепло напитка до 6 часов.",
            supportPhone = "+78005550105"
        ),
        Product(
            id = 6,
            title = "Внешний аккумулятор PowerCore 20000",
            article = "MP-63490",
            category = "Электроника",
            price = 3290,
            seller = "ООО ТехноМаркет",
            rating = 4.9,
            deliveryDays = 2,
            description = "Портативный аккумулятор емкостью 20000 мАч с быстрой зарядкой Power Delivery 20 Вт и двумя разъемами USB.",
            supportPhone = "+78005550101"
        )
    )

    fun getAll(): List<Product> {
        return products
    }

    fun getById(id: Int): Product? {
        for (item in products) {
            if (item.id == id) {
                return item
            }
        }
        return null
    }
}
