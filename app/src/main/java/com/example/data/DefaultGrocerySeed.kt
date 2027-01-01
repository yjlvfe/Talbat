package com.example.data

data class SeedItem(
    val name: String,
    val emoji: String,
    val artKey: String,
    val badge: String = ""
)

data class SeedCategory(
    val name: String,
    val emoji: String,
    val items: List<SeedItem>
)

object DefaultGrocerySeed {
    val categories: List<SeedCategory> = listOf(
        // 1. الخضروات والورقيات — User's exact 19 items FIRST, then extras
        SeedCategory(
            name = "الخضروات والورقيات",
            emoji = "🥬",
            items = listOf(
                SeedItem("طماط", "🍅", "tomato"),
                SeedItem("بصل", "🧅", "onion"),
                SeedItem("بطاط", "🥔", "potato"),
                SeedItem("بطاط حلوة", "🍠", "sweet_potato"),
                SeedItem("ثوم", "🧄", "garlic"),
                SeedItem("خيار", "🥒", "cucumber"),
                SeedItem("كوسة", "🥒", "zucchini"),
                SeedItem("بيبار", "🫑", "bell_pepper_green"),
                SeedItem("باذنجان", "🍆", "eggplant"),
                SeedItem("جزر", "🥕", "carrot"),
                SeedItem("بسباس أخضر", "🌶️", "chili_green"),
                SeedItem("خس أخضر", "🥬", "lettuce"),
                SeedItem("ملفوف", "🥬", "cabbage"),
                SeedItem("كزبرة", "🌿", "herb_coriander"),
                SeedItem("نعناع", "🌿", "herb_mint"),
                SeedItem("ملوخية", "🌿", "herb_molokhia"),
                SeedItem("كراث", "🌱", "leek"),
                SeedItem("ليمون صغير", "🍋", "lime_small"),
                SeedItem("زنجبيل أخضر", "🫚", "ginger"),
                // Bonus vegetables
                SeedItem("فلفل رومي ألوان", "🫑", "bell_pepper_mix"),
                SeedItem("بقدونس", "🌿", "herb_parsley"),
                SeedItem("جرجير", "🥗", "herb_arugula"),
                SeedItem("شبت", "🌿", "herb_dill"),
                SeedItem("سبانخ", "🥬", "herb_spinach"),
                SeedItem("بصل أخضر", "🌱", "spring_onion"),
                SeedItem("ليمون كبير", "🍋", "lemon_large"),
                SeedItem("باميا", "🫛", "okra"),
                SeedItem("فاصولياء خضراء", "🫛", "green_beans"),
                SeedItem("بروكلي", "🥦", "broccoli"),
                SeedItem("زهرة (قرنبيط)", "🥦", "cauliflower"),
                SeedItem("فطر (مشروم)", "🍄", "mushroom"),
                SeedItem("ذرة طازجة", "🌽", "corn"),
                SeedItem("شمندر (بنجر)", "🫜", "beetroot"),
                SeedItem("فجل أحمر", "🌶️", "radish"),
                SeedItem("يقطين (قرع)", "🎃", "pumpkin"),
                SeedItem("طماطم كرزية", "🍅", "cherry_tomato")
            )
        ),

        // 2. الفواكه — User's exact 13 items FIRST, then extras
        SeedCategory(
            name = "الفواكه",
            emoji = "🍎",
            items = listOf(
                SeedItem("موز", "🍌", "banana"),
                SeedItem("تفاح", "🍎", "apple_red"),
                SeedItem("كمثرى", "🍐", "pear"),
                SeedItem("برتقال", "🍊", "orange"),
                SeedItem("يوسفي", "🍊", "tangerine"),
                SeedItem("مانجا", "🥭", "mango"),
                SeedItem("عنب", "🍇", "grapes"),
                SeedItem("نكتارين", "🍑", "nectarine"),
                SeedItem("كيوي", "🥝", "kiwi"),
                SeedItem("رمان", "🍎", "pomegranate"),
                SeedItem("شمام", "🍈", "cantaloupe"),
                SeedItem("رطب", "🌴", "dates_rutab"),
                SeedItem("تمر", "🌴", "dates_tamr"),
                // Bonus fruits
                SeedItem("تفاح أخضر", "🍏", "apple_green"),
                SeedItem("بطيخ (حبحب)", "🍉", "watermelon"),
                SeedItem("فراولة", "🍓", "strawberry"),
                SeedItem("أناناس", "🍍", "pineapple"),
                SeedItem("خوخ", "🍑", "peach"),
                SeedItem("مشمش", "🍑", "apricot"),
                SeedItem("كرز", "🍒", "cherry"),
                SeedItem("توت أزرق", "🫐", "blueberry"),
                SeedItem("توت أحمر", "🍓", "raspberry"),
                SeedItem("أفوكادو", "🥑", "avocado"),
                SeedItem("جوافة", "🍐", "guava"),
                SeedItem("برقوق", "🫐", "plum"),
                SeedItem("تين", "🍇", "fig"),
                SeedItem("جوز الهند", "🥥", "coconut")
            )
        ),

        // 3. اللحوم والمجمدات — User's exact items + دقة (لحم مفروم مجمد) FIRST, then extras
        SeedCategory(
            name = "اللحوم والمجمدات",
            emoji = "🥩",
            items = listOf(
                SeedItem("دقة (لحم مفروم مجمد)", "🥩", "daqqa_packed", badge = "مجمد"),
                SeedItem("دجاج", "🍗", "whole_chicken_pack"),
                SeedItem("كبدة دجاج", "🥩", "chicken_liver_tray"),
                SeedItem("بطاطس جاهزة للقلي", "🍟", "frozen_fries_bag", badge = "مجمد"),
                SeedItem("كنافة", "🥧", "kunafa_pack", badge = "مجمد"),
                // Bonus meats & frozen
                SeedItem("صدور دجاج فيليه", "🍗", "chicken_breast_tray"),
                SeedItem("أفخاذ دجاج", "🍗", "chicken_legs_tray"),
                SeedItem("دجاج مفروم", "🍗", "minced_chicken_pack", badge = "مجمد"),
                SeedItem("لحم غنم", "🥩", "lamb_meat_tray"),
                SeedItem("لحم حاشي", "🥩", "camel_meat_tray"),
                SeedItem("لحم بقري", "🥩", "beef_meat_tray"),
                SeedItem("كبدة غنم", "🥩", "lamb_liver_tray"),
                SeedItem("سمك فيليه", "🐟", "fish_fillet_pack", badge = "مجمد"),
                SeedItem("روبيان (جمبري)", "🍤", "shrimp_pack", badge = "مجمد"),
                SeedItem("برجر لحم", "🍔", "beef_burger_box", badge = "مجمد"),
                SeedItem("برجر دجاج", "🍔", "chicken_burger_box", badge = "مجمد"),
                SeedItem("ناجتس دجاج", "🍗", "nuggets_bag", badge = "مجمد"),
                SeedItem("نقانق (هوت دوج)", "🌭", "hotdog_pack", badge = "مجمد"),
                SeedItem("ملوخية مجمدة", "🌿", "frozen_molokhia_bag", badge = "مجمد"),
                SeedItem("باميا مجمدة", "🫛", "frozen_okra_bag", badge = "مجمد"),
                SeedItem("بازلاء مجمدة", "🫛", "frozen_peas_bag", badge = "مجمد"),
                SeedItem("خضار مشكلة مجمدة", "🥗", "frozen_mix_veg_bag", badge = "مجمد"),
                SeedItem("ذرة مجمدة", "🌽", "frozen_corn_bag", badge = "مجمد"),
                SeedItem("رقائق سمبوسة", "🥟", "samosa_pack", badge = "مجمد"),
                SeedItem("بف باستري", "🥐", "puff_pastry_pack", badge = "مجمد"),
                SeedItem("آيس كريم", "🍨", "ice_cream_tub", badge = "مجمد")
            )
        ),

        // 4. الألبان والأجبان والبيض — User's exact 15 items FIRST, then extras
        SeedCategory(
            name = "الألبان والأجبان والبيض",
            emoji = "🥛",
            items = listOf(
                SeedItem("بيض", "🥚", "egg_carton"),
                SeedItem("حليب", "🥛", "milk_bottle"),
                SeedItem("حليب لونا (شاي)", "🥫", "luna_milk_can"),
                SeedItem("حليب ممتاز", "🥛", "milk_powder_tin"),
                SeedItem("لبن", "🥛", "laban_bottle"),
                SeedItem("زبادي", "🥣", "yogurt_cup"),
                SeedItem("قشطة", "🥛", "qishta_can"),
                SeedItem("جبنة مثلثات", "🧀", "triangle_cheese_box"),
                SeedItem("جبنة موزاريلا", "🧀", "mozzarella_bag"),
                SeedItem("جبنة سائلة", "🫙", "liquid_cheese_jar"),
                SeedItem("جبنة بيضاء", "🧀", "white_cheese_pack"),
                SeedItem("جبنة شيدر", "🧀", "cheddar_tin"),
                SeedItem("جبنة برايد", "🧀", "sliced_cheese_pack"),
                SeedItem("زبدة", "🧈", "butter_block"),
                SeedItem("سمن القمرية", "🧈", "ghee_tin"),
                // Bonus dairy
                SeedItem("بيض بلدي", "🥚", "brown_egg_carton"),
                SeedItem("حليب مبخر", "🥫", "evaporated_milk_can"),
                SeedItem("حليب مكثف محلى", "🥫", "condensed_milk_can"),
                SeedItem("حليب شوكولاتة", "🍫", "choco_milk_pack"),
                SeedItem("لبنة", "🥣", "labneh_tub"),
                SeedItem("كريمة طبخ", "🥛", "cooking_cream_carton"),
                SeedItem("كريمة خفق", "🧁", "whipping_cream_carton"),
                SeedItem("جبنة مربعات (كيري)", "🧀", "square_cheese_box"),
                SeedItem("جبنة فيتا", "🧀", "feta_cheese_pack"),
                SeedItem("جبنة حلوم", "🧀", "halloumi_pack")
            )
        ),

        // 5. المواد الغذائية — User's exact 31 items FIRST, then extras
        SeedCategory(
            name = "المواد الغذائية",
            emoji = "🛒",
            items = listOf(
                SeedItem("رز أبو سنبلتين", "🍚", "rice_bag_green"),
                SeedItem("رز أبو بنت", "🍚", "rice_bag_red"),
                SeedItem("زيت طبخ", "🫗", "cooking_oil_jug"),
                SeedItem("زيت زيتون", "🫒", "olive_oil_bottle"),
                SeedItem("سكر", "🧂", "sugar_bag"),
                SeedItem("ملح", "🧂", "salt_canister"),
                SeedItem("دقيق أبيض", "🌾", "white_flour_bag"),
                SeedItem("دقيق أسمر", "🌾", "brown_flour_bag"),
                SeedItem("مكرونة", "🍝", "pasta_bag"),
                SeedItem("شعيرية", "🍜", "vermicelli_pack"),
                SeedItem("شعيرية باكستانية", "🍜", "pakistani_vermicelli"),
                SeedItem("إندومي", "🍜", "indomie_pack"),
                SeedItem("عسل", "🍯", "honey_jar"),
                SeedItem("طحينية", "🫙", "tahini_jar"),
                SeedItem("شطة", "🌶️", "hot_sauce_bottle"),
                SeedItem("كاتشب", "🍅", "ketchup_bottle"),
                SeedItem("مايونيز", "🫙", "mayo_jar"),
                SeedItem("خل", "🫗", "vinegar_bottle"),
                SeedItem("خميرة فورية", "🧁", "yeast_pack"),
                SeedItem("بيكنج بودر", "🧁", "baking_powder_tin"),
                SeedItem("فانيليا", "🧁", "vanilla_bottle"),
                SeedItem("نشا", "🌾", "cornstarch_box"),
                SeedItem("بيكربونات الصوديوم", "🧂", "baking_soda_box"),
                SeedItem("كريم كراميل", "🍮", "creme_caramel_box"),
                SeedItem("جيلي", "🍮", "jelly_box"),
                SeedItem("دريم ويب", "🧁", "dream_whip_box"),
                SeedItem("سميد", "🌾", "semolina_bag"),
                SeedItem("ماء الزهر", "🌸", "rose_water_bottle"),
                SeedItem("بسكوت", "🍪", "biscuit_pack"),
                SeedItem("كاكاو", "🍫", "cocoa_tin"),
                SeedItem("فصفص دوار الشمس", "🌻", "sunflower_seeds_bag"),
                // Bonus pantry
                SeedItem("رز بسمتي", "🍚", "rice_bag_gold"),
                SeedItem("رز مصري", "🍚", "rice_bag_blue"),
                SeedItem("شوفان", "🥣", "oats_tin"),
                SeedItem("كورن فليكس", "🥣", "cereal_box"),
                SeedItem("عدس أحمر", "🫘", "red_lentils_bag"),
                SeedItem("برغل", "🌾", "bulgur_bag"),
                SeedItem("مربى", "🍓", "jam_jar"),
                SeedItem("زبدة فول سوداني", "🥜", "peanut_butter_jar"),
                SeedItem("شوكولاتة دهن (نوتيلا)", "🍫", "nutella_jar"),
                SeedItem("دبس رمان", "🫗", "pomegranate_molasses"),
                SeedItem("صويا صوص", "🫗", "soy_sauce_bottle"),
                SeedItem("خل تفاح", "🍎", "apple_vinegar_bottle")
            )
        ),

        // 6. المعلبات والبقوليات — User's exact 7 items FIRST, then extras
        SeedCategory(
            name = "المعلبات والبقوليات",
            emoji = "🥫",
            items = listOf(
                SeedItem("تونة", "🐟", "tuna_can"),
                SeedItem("صلصة طماطم", "🥫", "tomato_paste_can"),
                SeedItem("فاصولياء حمراء", "🫘", "red_beans_can"),
                SeedItem("فاصولياء بيضاء", "🫘", "white_beans_can"),
                SeedItem("بازيلياء", "🫛", "peas_can"),
                SeedItem("فول معلب", "🥫", "ful_can"),
                SeedItem("فول مجروش", "🫘", "split_fava_bag"),
                // Bonus canned
                SeedItem("سردين معلب", "🐟", "sardines_can"),
                SeedItem("حمص معلب", "🫘", "chickpeas_can"),
                SeedItem("ذرة معلبة", "🌽", "corn_can"),
                SeedItem("فطر معلب", "🍄", "mushroom_can"),
                SeedItem("زيتون أخضر", "🫒", "green_olives_jar"),
                SeedItem("زيتون أسود", "🫒", "black_olives_jar"),
                SeedItem("مخلل خيار", "🥒", "pickles_jar"),
                SeedItem("ورق عنب معلب", "🥫", "grape_leaves_jar")
            )
        ),

        // 7. البهارات والمشروبات — User's exact 19 items FIRST, then extras
        SeedCategory(
            name = "البهارات والمشروبات",
            emoji = "☕",
            items = listOf(
                SeedItem("شاهي أحمر", "🫖", "red_tea_box"),
                SeedItem("شاهي أخضر", "🍵", "green_tea_box"),
                SeedItem("نسكافيه", "☕", "nescafe_jar"),
                SeedItem("عصير", "🧃", "juice_carton"),
                SeedItem("بهارات مندي", "🌶️", "spice_mandi"),
                SeedItem("بهار كبسة", "🌶️", "spice_kabsa"),
                SeedItem("مرقة دجاج", "🍲", "bouillon_box"),
                SeedItem("ثوم بودرة", "🧄", "spice_garlic"),
                SeedItem("بصل بودرة", "🧅", "spice_onion"),
                SeedItem("بسباس عدني", "🌶️", "spice_red_chili"),
                SeedItem("حراق بودرة", "🌶️", "spice_chili_powder"),
                SeedItem("كمون", "🌿", "spice_cumin"),
                SeedItem("فلفل أسود", "⚫", "spice_black_pepper"),
                SeedItem("هيل", "🌿", "spice_cardamom"),
                SeedItem("قرنفل", "🌿", "spice_cloves"),
                SeedItem("قرفة", "🪵", "spice_cinnamon"),
                SeedItem("هرد", "🟡", "spice_turmeric"),
                SeedItem("حبة سوداء", "⚫", "spice_nigella"),
                SeedItem("ورق غار", "🍃", "spice_bay_leaf"),
                // Bonus spices & drinks
                SeedItem("قهوة عربية", "☕", "arabic_coffee_bag"),
                SeedItem("قهوة تركية", "☕", "turkish_coffee_pack"),
                SeedItem("كابتشينو", "☕", "cappuccino_box"),
                SeedItem("مياه شرب (كرتون)", "💧", "water_pack"),
                SeedItem("مشروبات غازية", "🥤", "soda_can"),
                SeedItem("بهارات مشكلة", "🧂", "spice_mixed"),
                SeedItem("بابريكا", "🌶️", "spice_paprika"),
                SeedItem("كزبرة مطحونة", "🌿", "spice_coriander"),
                SeedItem("ليمون أسود (لومي)", "🍋", "dried_lime"),
                SeedItem("زعتر", "🌿", "spice_zaatar"),
                SeedItem("سماق", "🌶️", "spice_sumac")
            )
        ),

        // 8. المنظفات والمنزل — User's exact 15 items FIRST, then extras
        SeedCategory(
            name = "المنظفات والمنزل",
            emoji = "🧴",
            items = listOf(
                SeedItem("سائل صحون (جنتو / سنوفا)", "🧴", "dish_soap_bottle"),
                SeedItem("صابون ملابس", "🧺", "laundry_detergent_box"),
                SeedItem("كلوركس أبيض", "🧴", "clorox_white_jug"),
                SeedItem("كلوركس ملابس ملونة", "🧴", "clorox_color_jug"),
                SeedItem("معطر ملابس", "🌸", "fabric_softener_jug"),
                SeedItem("مطهر (ديتول / نيون)", "🧪", "dettol_bottle"),
                SeedItem("فلاش", "🧴", "flash_cleaner_bottle"),
                SeedItem("مناديل", "🧻", "tissue_box"),
                SeedItem("سفر طعام", "🍽️", "table_cover_roll"),
                SeedItem("أكياس حراري صغير", "🛍️", "zip_bags_small"),
                SeedItem("أكياس حراري كبير", "🛍️", "zip_bags_large"),
                SeedItem("أكياس مقاس 10 و 12 و 14", "🛍️", "plastic_bags_roll"),
                SeedItem("كاسات سفري", "🥤", "paper_cups_stack"),
                SeedItem("فحم", "🔥", "charcoal_bag"),
                SeedItem("بطاريات ريموت", "🔋", "aaa_batteries"),
                // Bonus household
                SeedItem("مناديل رول مطبخ", "🧻", "kitchen_towel_roll"),
                SeedItem("مناديل حمام", "🧻", "toilet_paper_pack"),
                SeedItem("مناديل مبللة", "🧻", "wet_wipes_pack"),
                SeedItem("ورق قصدير", "🍽️", "foil_roll_box"),
                SeedItem("ورق زبدة", "📄", "parchment_box"),
                SeedItem("نايلون تغليف", "📦", "cling_wrap_box"),
                SeedItem("أكياس نفايات", "🗑️", "trash_bags_roll"),
                SeedItem("إسفنج وسلك مواعين", "🧽", "dish_sponge"),
                SeedItem("قفازات مطبخ", "🧤", "rubber_gloves"),
                SeedItem("ملمع زجاج", "✨", "glass_spray_bottle"),
                SeedItem("معطر جو", "💨", "air_freshener_can")
            )
        ),

        // 9. العناية والصيدلية — User's exact 19 items FIRST, then extras
        SeedCategory(
            name = "العناية والصيدلية",
            emoji = "💊",
            items = listOf(
                SeedItem("شامبو", "🧴", "shampoo_bottle"),
                SeedItem("صابون جسم", "🧼", "body_soap_bar"),
                SeedItem("معجون أسنان", "🪥", "toothpaste_tube"),
                SeedItem("فرشاة أسنان", "🪥", "toothbrush_pack"),
                SeedItem("خيط أسنان", "🦷", "dental_floss"),
                SeedItem("كريم فاتيكا", "🧴", "vatika_jar"),
                SeedItem("فازلين", "🫙", "vaseline_jar"),
                SeedItem("زيت نارجيل", "🥥", "coconut_oil_bottle"),
                SeedItem("حلاقة سفري", "🪒", "disposable_razors"),
                SeedItem("ربطات شعر", "🎀", "hair_ties"),
                SeedItem("حفايظ", "👶", "diapers_pack"),
                SeedItem("كمامات", "😷", "surgical_mask"),
                SeedItem("بانادول", "💊", "panadol_box"),
                SeedItem("فولتارين", "💊", "voltaren_tube"),
                SeedItem("فكس", "🫙", "vicks_jar"),
                SeedItem("دواء ضغط", "💊", "bp_medicine_blister"),
                SeedItem("دواء حساسية", "💊", "allergy_medicine_box"),
                SeedItem("فيتامين د مع مغنيسيوم", "💊", "vitamin_d_bottle"),
                SeedItem("يوني فريش مرطب للعين", "👁️", "eye_drops_bottle"),
                // Bonus care & pharmacy
                SeedItem("بلسم شعر", "🧴", "conditioner_bottle"),
                SeedItem("غسول يدين", "🧼", "hand_wash_pump"),
                SeedItem("غسول وجه", "🫧", "face_wash_tube"),
                SeedItem("مزيل عرق", "🧴", "deodorant_rollon"),
                SeedItem("لوشن مرطب", "🧴", "body_lotion_bottle"),
                SeedItem("أعواد أذن", "🩺", "cotton_buds_box"),
                SeedItem("مناديل أطفال", "👶", "baby_wipes_pack"),
                SeedItem("لصقات جروح", "🩹", "bandages_box"),
                SeedItem("مسحات طبية", "🩹", "alcohol_swabs_box"),
                SeedItem("فيتامين سي", "🍊", "vitamin_c_tube")
            )
        ),

        // 10. المخبوزات والحلويات (Bonus Category)
        SeedCategory(
            name = "المخبوزات والحلويات",
            emoji = "🥖",
            items = listOf(
                SeedItem("خبز أبيض", "🫓", "pita_white"),
                SeedItem("خبز بر (أسمر)", "🫓", "pita_brown"),
                SeedItem("خبز صامولي", "🥖", "samoli_roll"),
                SeedItem("خبز توست", "🍞", "toast_loaf"),
                SeedItem("خبز تورتيلا", "🌮", "tortilla_pack"),
                SeedItem("خبز برجر", "🍔", "burger_buns"),
                SeedItem("خبز تميس", "🫓", "tamees_bread"),
                SeedItem("شابورة", "🥖", "rusk_pack"),
                SeedItem("كرواسون", "🥐", "croissant"),
                SeedItem("فطائر مشكلة", "🥐", "fatayer_pack"),
                SeedItem("معمول تمر", "🍪", "maamoul_box"),
                SeedItem("كيك جاهز", "🍰", "cake_slice"),
                SeedItem("دونات", "🍩", "donut"),
                SeedItem("كوكيز", "🍪", "cookies_pack"),
                SeedItem("بقسماط", "🍞", "breadcrumbs_pack")
            )
        ),

        // 11. الوجبات الخفيفة والمكسرات (Bonus Category)
        SeedCategory(
            name = "الوجبات الخفيفة والمكسرات",
            emoji = "🍿",
            items = listOf(
                SeedItem("شيبس", "🥔", "chips_bag"),
                SeedItem("فشار (بوب كورن)", "🍿", "popcorn_bag"),
                SeedItem("مكسرات مشكلة", "🥜", "mixed_nuts_pack"),
                SeedItem("فستق", "🥜", "pistachio_pack"),
                SeedItem("كاجو", "🥜", "cashew_pack"),
                SeedItem("لوز", "🥜", "almond_pack"),
                SeedItem("جوز (عين الجمل)", "🥜", "walnut_pack"),
                SeedItem("فول سوداني", "🥜", "peanuts_pack"),
                SeedItem("زبيب", "🍇", "raisins_pack"),
                SeedItem("شوكولاتة", "🍫", "chocolate_bar"),
                SeedItem("ويفر", "🧇", "wafer_pack"),
                SeedItem("بسكويت شاي", "🍪", "tea_biscuits_pack"),
                SeedItem("حلاوة طحينية", "🍯", "halawa_tub"),
                SeedItem("علكة", "🍬", "gum_pack")
            )
        )
    )

    fun guessArtKeyForName(name: String): String {
        val n = name.trim()
        return when {
            n.contains("دقة") || n.contains("دقه") || n.contains("مفروم") -> "daqqa_packed"
            n.contains("طماط") -> "tomato"
            n.contains("بصل") -> "onion"
            n.contains("بطاط") -> "potato"
            n.contains("خيار") -> "cucumber"
            n.contains("كوس") -> "zucchini"
            n.contains("ثوم") -> "garlic"
            n.contains("جزر") -> "carrot"
            n.contains("باذنجان") -> "eggplant"
            n.contains("فلفل") || n.contains("بسباس") -> "chili_green"
            n.contains("ليمون") -> "lemon_large"
            n.contains("موز") -> "banana"
            n.contains("تفاح") -> "apple_red"
            n.contains("برتقال") || n.contains("يوسف") -> "orange"
            n.contains("عنب") -> "grapes"
            n.contains("بطيخ") || n.contains("حبحب") -> "watermelon"
            n.contains("فراول") -> "strawberry"
            n.contains("مانج") -> "mango"
            n.contains("دجاج") -> "whole_chicken_pack"
            n.contains("لحم") || n.contains("كبد") -> "lamb_meat_tray"
            n.contains("سمك") -> "fish_fillet_pack"
            n.contains("تون") -> "tuna_can"
            n.contains("جمبري") || n.contains("روبيان") -> "shrimp_pack"
            n.contains("بيض") -> "egg_carton"
            n.contains("حليب") -> "milk_bottle"
            n.contains("لبن") -> "laban_bottle"
            n.contains("زباد") -> "yogurt_cup"
            n.contains("قشط") -> "qishta_can"
            n.contains("جبن") -> "triangle_cheese_box"
            n.contains("زبد") -> "butter_block"
            n.contains("سمن") -> "ghee_tin"
            n.contains("خبز") || n.contains("توست") -> "toast_loaf"
            n.contains("رز") -> "rice_bag_green"
            n.contains("مكرون") -> "pasta_bag"
            n.contains("زيت زيتون") -> "olive_oil_bottle"
            n.contains("زيت") -> "cooking_oil_jug"
            n.contains("عسل") -> "honey_jar"
            n.contains("قهو") || n.contains("نسكاف") -> "nescafe_jar"
            n.contains("شاهي") || n.contains("شاي") -> "red_tea_box"
            n.contains("عصير") -> "juice_carton"
            n.contains("ماء") || n.contains("مياه") -> "water_pack"
            n.contains("شوكول") -> "chocolate_bar"
            n.contains("شيبس") -> "chips_bag"
            n.contains("صابون") -> "body_soap_bar"
            n.contains("شامبو") -> "shampoo_bottle"
            n.contains("كلور") -> "clorox_white_jug"
            n.contains("صحون") -> "dish_soap_bottle"
            n.contains("ديتول") || n.contains("مطهر") -> "dettol_bottle"
            n.contains("مناديل") -> "tissue_box"
            n.contains("أكياس") || n.contains("اكياس") -> "plastic_bags_roll"
            n.contains("دواء") || n.contains("بانادول") -> "panadol_box"
            n.contains("فيتامين") -> "vitamin_d_bottle"
            else -> ""
        }
    }

    fun guessEmojiForName(name: String, fallback: String = "🛍️"): String {
        val n = name.trim()
        return when {
            n.contains("طماط") -> "🍅"
            n.contains("بصل") -> "🧅"
            n.contains("بطاط") -> "🥔"
            n.contains("خيار") || n.contains("كوس") -> "🥒"
            n.contains("ثوم") -> "🧄"
            n.contains("جزر") -> "🥕"
            n.contains("فلفل") || n.contains("بسباس") || n.contains("حراق") -> "🌶️"
            n.contains("ليمون") -> "🍋"
            n.contains("موز") -> "🍌"
            n.contains("تفاح") -> "🍎"
            n.contains("برتقال") || n.contains("يوسف") -> "🍊"
            n.contains("عنب") -> "🍇"
            n.contains("بطيخ") || n.contains("حبحب") -> "🍉"
            n.contains("فراول") -> "🍓"
            n.contains("مانج") -> "🥭"
            n.contains("دجاج") -> "🍗"
            n.contains("لحم") || n.contains("دقة") || n.contains("دقه") || n.contains("كبد") -> "🥩"
            n.contains("سمك") || n.contains("تون") -> "🐟"
            n.contains("جمبري") || n.contains("روبيان") -> "🍤"
            n.contains("بيض") -> "🥚"
            n.contains("حليب") || n.contains("لبن") -> "🥛"
            n.contains("جبن") -> "🧀"
            n.contains("زبد") || n.contains("سمن") -> "🧈"
            n.contains("خبز") || n.contains("توست") || n.contains("صامول") -> "🥖"
            n.contains("رز") -> "🍚"
            n.contains("مكرون") || n.contains("شعير") -> "🍝"
            n.contains("زيت") -> "🫒"
            n.contains("عسل") -> "🍯"
            n.contains("قهو") || n.contains("نسكاف") -> "☕"
            n.contains("شاهي") || n.contains("شاي") -> "🫖"
            n.contains("عصير") -> "🧃"
            n.contains("شوكول") || n.contains("كاكاو") -> "🍫"
            n.contains("صابون") || n.contains("غسول") -> "🧼"
            n.contains("شامبو") || n.contains("كلور") || n.contains("سائل") -> "🧴"
            n.contains("مناديل") -> "🧻"
            n.contains("دواء") || n.contains("فيتامين") || n.contains("بانادول") -> "💊"
            else -> fallback
        }
    }
}
