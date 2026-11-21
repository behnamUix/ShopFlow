package com.behnamuix.shopflow.features.home.data.remote.dto.home

import com.behnamuix.shopflow.R


data class ProductModelDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val discountPercentage: Double,
    val rating: Double,
    val stock: Int,
    val tags: List<String>,
    val brand: String?,
    val sku: String,
    val weight: Int,
    val dimensions: ProductDimensionsDto,
    val warrantyInformation: String,
    val shippingInformation: String,
    val availabilityStatus: String,
    val reviews: List<ProductReviewDto>,
    val returnPolicy: String,
    val minimumOrderQuantity: Int,
    val images: List<String>,
    val thumbnail: String
)

data class ProductDimensionsDto(
    val width: Double,
    val height: Double,
    val depth: Double
)
data class ProductReviewDto(
    val rating: Int,
    val comment: String,
    val date: String,
    val reviewerName: String,
    val reviewerEmail: String
)

data class MainCategory(
    val id: Int,
    val title: String,
    val image: String,
    val subCategories: List<Category>
)

data class Category(
    val id: Int,
    val title: String,
    val image: String
)

object FakeCategories {

    val mainCategories = listOf(
        MainCategory(
            id = 1,
            title = "زیبایی و بهداشت",
            image = "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400",
            subCategories = listOf(
                Category(1, "آرایش صورت", "https://images.unsplash.com/photo-1596462502278-27bfdc403348?w=400"),
                Category(2, "آرایش چشم", "https://images.unsplash.com/photo-1512496015851-a90fb38ba796?w=400"),
                Category(3, "آرایش لب", "https://images.unsplash.com/photo-1586495777744-4413f21062fa?w=400"),
                Category(4, "عطر و ادکلن", "https://images.unsplash.com/photo-1541643600914-78b084683601?w=400"),
                Category(5, "مراقبت پوست", "https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=400"),
                Category(6, "ضد آفتاب", "https://images.unsplash.com/photo-1556228720-195a672e8a03?w=400"),
                Category(7, "ماسک صورت", "https://images.unsplash.com/photo-1570172619644-dfd03ed5d881?w=400"),
                Category(8, "پاک کننده صورت", "https://images.unsplash.com/photo-1556229010-6c3f2f9c4e5d?w=400"),
                Category(9, "مراقبت مو", "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=400"),
                Category(10, "شامپو و نرم کننده", "https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=400"),
                Category(11, "لوازم اصلاح", "https://images.unsplash.com/photo-1621607512214-68297480165e?w=400"),
                Category(12, "بهداشت دهان و دندان", "https://images.unsplash.com/photo-1609840114035-3c981b782dfe?w=400"),
                Category(13, "ابزار آرایشی", "https://images.unsplash.com/photo-1526045478516-99145907023c?w=400"),
                Category(14, "محصولات بهداشتی", "https://images.unsplash.com/photo-1584308666744-24d5c474f2ae?w=400"),
                Category(15, "لوازم ناخن", "https://images.unsplash.com/photo-1610992015732-2449b76344bc?w=400")
            )
        ),

        MainCategory(
            id = 2,
            title = "پوشاک",
            image = "https://images.unsplash.com/photo-1483985988355-763728e1935b?w=400",
            subCategories = listOf(
                Category(16, "پیراهن مردانه", "https://images.unsplash.com/photo-1596755094514-f87e34085b2c?w=400"),
                Category(17, "تیشرت مردانه", "https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400"),
                Category(18, "شلوار مردانه", "https://images.unsplash.com/photo-1473966968600-fa801b869a1a?w=400"),
                Category(19, "کفش مردانه", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400"),
                Category(20, "لباس زنانه", "https://images.unsplash.com/photo-1483985988355-763728e1935b?w=400"),
                Category(21, "مانتو", "https://images.unsplash.com/photo-1548624149-f4b6a4a5c9a0?w=400"),
                Category(22, "لباس مجلسی", "https://images.unsplash.com/photo-1539008835657-9e8e9680c956?w=400"),
                Category(23, "شلوار زنانه", "https://images.unsplash.com/photo-1541099649105-f69ad21f3246?w=400"),
                Category(24, "کفش زنانه", "https://images.unsplash.com/photo-1543163521-1bf539c55dd2?w=400"),
                Category(25, "لباس ورزشی", "https://images.unsplash.com/photo-1518611012118-696072aa579a?w=400"),
                Category(26, "لباس کودک", "https://images.unsplash.com/photo-1519238263530-99bdd11df2ea?w=400"),
                Category(27, "لباس نوزاد", "https://images.unsplash.com/photo-1519689680058-324335c77eba?w=400"),
                Category(28, "هودی و سویشرت", "https://images.unsplash.com/photo-1556821840-3a63f95609a7?w=400"),
                Category(29, "لباس زیر", "https://images.unsplash.com/photo-1576566588028-4147f384d5b2?w=400"),
                Category(30, "جوراب", "https://images.unsplash.com/photo-1586350977771-b3b0abd50c82?w=400"),
                Category(31, "لباس زمستانی", "https://images.unsplash.com/photo-1544923246-77307dd654cb?w=400"),
                Category(32, "لباس تابستانی", "https://images.unsplash.com/photo-1523381210434-271e8be1b52b?w=400")
            )
        ),

        MainCategory(
            id = 3,
            title = "اکسسوری",
            image = "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400",
            subCategories = listOf(
                Category(33, "ساعت مردانه", "https://images.unsplash.com/photo-1524805444758-089113d48a6d?w=400"),
                Category(34, "ساعت زنانه", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400"),
                Category(35, "عینک آفتابی", "https://images.unsplash.com/photo-1511499767150-a48a237f0083?w=400"),
                Category(36, "کیف زنانه", "https://images.unsplash.com/photo-1584917865442-de89df76afd3?w=400"),
                Category(37, "کیف مردانه", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400"),
                Category(38, "زیورآلات", "https://images.unsplash.com/photo-1611652022419-a9419f74343d?w=400"),
                Category(39, "گردنبند", "https://images.unsplash.com/photo-1599643478518-a784e5dc4c8f?w=400"),
                Category(40, "دستبند", "https://images.unsplash.com/photo-157 bracelet?w=400"),
                Category(41, "انگشتر", "https://images.unsplash.com/photo-1605100804763-247f67b3557e?w=400"),
                Category(42, "گوشواره", "https://images.unsplash.com/photo-1535632066927-ab7c9ab60908?w=400"),
                Category(43, "کلاه", "https://images.unsplash.com/photo-帽子?w=400"),
                Category(44, "شال و روسری", "https://images.unsplash.com/photo-1601924994987-69e26d50dc26?w=400"),
                Category(45, "کمربند", "https://images.unsplash.com/photo-1624222247344-550fb8c5f6a?w=400"),
                Category(46, "کیف پول", "https://images.unsplash.com/photo-1627123424574-724758594e93?w=400"),
                Category(47, "اکسسوری مو", "https://images.unsplash.com/photo-1522337360788-8b13dee7a37e?w=400")
            )
        ),

        MainCategory(
            id = 4,
            title = "دیجیتال",
            image = "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400",
            subCategories = listOf(
                Category(48, "لپ تاپ", "https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400"),
                Category(49, "گوشی موبایل", "https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400"),
                Category(50, "تبلت", "https://images.unsplash.com/photo-1544244015-0df4b3ffc6b0?w=400"),
                Category(51, "هدفون و هدست", "https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400"),
                Category(52, "اسپیکر", "https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=400"),
                Category(53, "لوازم جانبی موبایل", "https://images.unsplash.com/photo-1512499617640-c74ae3a79d37?w=400"),
                Category(54, "شارژر", "https://images.unsplash.com/photo-1583394838336-acd977736f90?w=400"),
                Category(55, "پاوربانک", "https://images.unsplash.com/photo-1609592424530-8b7c5f6a5b4a?w=400"),
                Category(56, "ساعت هوشمند", "https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400"),
                Category(57, "دوربین دیجیتال", "https://images.unsplash.com/photo-1516035069371-29a1b244cc32?w=400"),
                Category(58, "کنسول بازی", "https://images.unsplash.com/photo-1486401899868-0e435ed851a4?w=400"),
                Category(59, "لوازم گیمینگ", "https://images.unsplash.com/photo-1593305841991-05c297ba4575?w=400"),
                Category(60, "کیبورد", "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=400"),
                Category(61, "ماوس", "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400"),
                Category(62, "مانیتور", "https://images.unsplash.com/photo-1527443224154-c4a3942d3acf?w=400"),
                Category(63, "قطعات کامپیوتر", "https://images.unsplash.com/photo-1587202372775-e229f172b9d7?w=400")
            )
        ),

        MainCategory(
            id = 5,
            title = "خانه و آشپزخانه",
            image = "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=400",
            subCategories = listOf(
                Category(64, "مبلمان", "https://images.unsplash.com/photo-1555041469-a586c61ea9bc?w=400"),
                Category(65, "دکوراسیون خانه", "https://images.unsplash.com/photo-1616486338812-3dadae4b4ace?w=400"),
                Category(66, "لوازم آشپزخانه", "https://images.unsplash.com/photo-1556911220-e15b29be8c8f?w=400"),
                Category(67, "ظروف غذاخوری", "https://images.unsplash.com/photo-1578749556568-bc2c40e68b61?w=400"),
                Category(68, "قابلمه و تابه", "https://images.unsplash.com/photo-1584990347449-a4f5e1e1d5d4?w=400"),
                Category(69, "لوازم برقی آشپزخانه", "https://images.unsplash.com/photo-1570222094114-d054a817e56b?w=400"),
                Category(70, "قهوه ساز", "https://images.unsplash.com/photo-1495474472287-4d71bcdd2085?w=400"),
                Category(71, "میز و صندلی", "https://images.unsplash.com/photo-1503602642458-232111445657?w=400"),
                Category(72, "نورپردازی", "https://images.unsplash.com/photo-1507473885765-e6ed057f782c?w=400"),
                Category(73, "فرش و قالیچه", "https://images.unsplash.com/photo-1600166898405-da9535204843?w=400"),
                Category(74, "پرده", "https://images.unsplash.com/photo-1618221195710-dd6b41faaea6?w=400"),
                Category(75, "سرویس خواب", "https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=400"),
                Category(76, "تشک و بالش", "https://images.unsplash.com/photo-1631049307264-da0ec9d70304?w=400"),
                Category(77, "لوازم نظافت", "https://images.unsplash.com/photo-1581578731548-c64695cc6952?w=400"),
                Category(78, "لوازم حمام", "https://images.unsplash.com/photo-1620626011761-996317b8d101?w=400"),
                Category(79, "لوازم ذخیره سازی", "https://images.unsplash.com/photo-1586023492125-27b2c045efd7?w=400")
            )
        ),

        MainCategory(
            id = 6,
            title = "سوپرمارکت",
            image = "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400",
            subCategories = listOf(
                Category(80, "مواد غذایی", "https://images.unsplash.com/photo-1542838132-92c53300491e?w=400"),
                Category(81, "لبنیات", "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=400"),
                Category(82, "نوشیدنی", "https://images.unsplash.com/photo-1544145945-f90425340c7e?w=400"),
                Category(83, "تنقلات", "https://images.unsplash.com/photo-1581937193456-5b7c0e4b3a0a?w=400"),
                Category(84, "شکلات و شیرینی", "https://images.unsplash.com/photo-1511381939415-e44015466834?w=400"),
                Category(85, "چای و قهوه", "https://images.unsplash.com/photo-1544787219-7f47ccb76574?w=400"),
                Category(86, "حبوبات", "https://images.unsplash.com/photo-1515543904379-6e8c4c3f9a4e?w=400"),
                Category(87, "برنج و غلات", "https://images.unsplash.com/photo-1586201375761-83865001e31c?w=400"),
                Category(88, "روغن و چاشنی", "https://images.unsplash.com/photo-1474979266404-7eaacbcd87c5?w=400"),
                Category(89, "گوشت و مرغ", "https://images.unsplash.com/photo-1607623814075-e51df1bdc82f?w=400"),
                Category(90, "ماهی و میگو", "https://images.unsplash.com/photo-1510130387422-82bed34b37e1?w=400"),
                Category(91, "میوه", "https://images.unsplash.com/photo-水果?w=400"),
                Category(92, "سبزیجات", "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400"),
                Category(93, "غذاهای آماده", "https://images.unsplash.com/photo-1547592180-85f173990554?w=400"),
                Category(94, "محصولات منجمد", "https://images.unsplash.com/photo- frozen?w=400"),
                Category(95, "محصولات رژیمی", "https://images.unsplash.com/photo-1490645935967-10de6ba17061?w=400")
            )
        ),

        MainCategory(
            id = 7,
            title = "وسایل نقلیه",
            image = "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?w=400",
            subCategories = listOf(
                Category(96, "خودرو", "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?w=400"),
                Category(97, "موتورسیکلت", "https://images.unsplash.com/photo-1558981806-ec527fa84c39?w=400"),
                Category(98, "لوازم یدکی خودرو", "https://images.unsplash.com/photo-1486262715619-67b85e0b08d3?w=400"),
                Category(99, "لوازم جانبی خودرو", "https://images.unsplash.com/photo-1492144534655-ae79c964c9d7?w=400"),
                Category(100, "روغن موتور", "https://images.unsplash.com/photo-1635784291633-3a4d7a9b9e9b?w=400"),
                Category(101, "لاستیک", "https://images.unsplash.com/photo-1558618666-fcd25c85cd64?w=400"),
                Category(102, "تجهیزات ایمنی", "https://images.unsplash.com/photo-1590736969955-71cc94901144?w=400"),
                Category(103, "لوازم موتورسیکلت", "https://images.unsplash.com/photo-1558981806-ec527fa84c39?w=400"),
                Category(104, "ابزار تعمیر خودرو", "https://images.unsplash.com/photo-1581092160562-40aa08e78837?w=400"),
                Category(105, "تجهیزات سفر خودرو", "https://images.unsplash.com/photo-1469854523086-cc02fe5d8800?w=400")
            )
        ),

        MainCategory(
            id = 8,
            title = "ورزش",
            image = "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=400",
            subCategories = listOf(
                Category(106, "لوازم ورزشی", "https://images.unsplash.com/photo-1517836357463-d25dfeac3438?w=400"),
                Category(107, "بدنسازی", "https://images.unsplash.com/photo-1534438327276-14e5300c3a48?w=400"),
                Category(108, "یوگا و پیلاتس", "https://images.unsplash.com/photo-1575052814086-f385e2e2ad0b?w=400"),
                Category(109, "دویدن", "https://images.unsplash.com/photo-1552674605-db6ffd4facb5?w=400"),
                Category(110, "دوچرخه", "https://images.unsplash.com/photo-1485965120184-e220f721d03e?w=400"),
                Category(111, "ورزش‌های توپی", "https://images.unsplash.com/photo-1519861531473-9200262188bf?w=400"),
                Category(112, "شنا", "https://images.unsplash.com/photo-1530549387789-4c4e6e8e9e9e?w=400"),
                Category(113, "کوهنوردی", "https://images.unsplash.com/photo-1551632811-561732d1e306?w=400"),
                Category(114, "کمپینگ", "https://images.unsplash.com/photo-1478131143081-80f7f84ca84d?w=400"),
                Category(115, "لباس ورزشی", "https://images.unsplash.com/photo-1518611012118-696072aa579a?w=400"),
                Category(116, "کفش ورزشی", "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400"),
                Category(117, "تجهیزات ورزشی خانگی", "https://images.unsplash.com/photo-1593079831268-3381b0db4a77?w=400"),
                Category(118, "ورزش‌های رزمی", "https://images.unsplash.com/photo-1555597673-b21d5c935865?w=400"),
                Category(119, "اسکی", "https://images.unsplash.com/photo-1517299321609-52687d1bc55a?w=400"),
                Category(120, "لوازم ورزشی کودک", "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=400")
            )
        ),

        MainCategory(
            id = 9,
            title = "کتاب و لوازم تحریر",
            image = "https://images.unsplash.com/photo-1507842217343-583bb7270b66?w=400",
            subCategories = listOf(
                Category(121, "کتاب رمان", "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400"),
                Category(122, "کتاب روانشناسی", "https://images.unsplash.com/photo-1474932430475-4d8b8c3b7c6b?w=400"),
                Category(123, "کتاب آموزشی", "https://images.unsplash.com/photo-1519682337058-a94d519337bc?w=400"),
                Category(124, "کتاب کودک", "https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400"),
                Category(125, "کتاب دانشگاهی", "https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400"),
                Category(126, "دفتر و کاغذ", "https://images.unsplash.com/photo-1531346878377-a5be20888e57?w=400"),
                Category(127, "خودکار و قلم", "https://images.unsplash.com/photo-1583485088034-697b5bc54ccd?w=400"),
                Category(128, "مداد و پاک کن", "https://images.unsplash.com/photo-1513364776144-60967b0f800f?w=400"),
                Category(129, "لوازم نقاشی", "https://images.unsplash.com/photo-1513364776144-60967b0f800f?w=400"),
                Category(130, "لوازم اداری", "https://images.unsplash.com/photo-1455390582262-044cdead277a?w=400"),
                Category(131, "کوله پشتی", "https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400"),
                Category(132, "بازی فکری", "https://images.unsplash.com/photo-1610890716171-6b1bb98ffd09?w=400")
            )
        ),

        MainCategory(
            id = 10,
            title = "اسباب بازی و کودک",
            image = "https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400",
            subCategories = listOf(
                Category(133, "اسباب بازی آموزشی", "https://images.unsplash.com/photo-1596461404969-9ae70f2830c1?w=400"),
                Category(134, "عروسک", "https://images.unsplash.com/photo-1559454403-b8fb88521f11?w=400"),
                Category(135, "ماشین اسباب بازی", "https://images.unsplash.com/photo-1594787318286-3d835c1d207f?w=400"),
                Category(136, "لگو", "https://images.unsplash.com/photo-1587654780291-39c9404d746b?w=400"),
                Category(137, "بازی فکری کودک", "https://images.unsplash.com/photo-1610890716171-6b1bb98ffd09?w=400"),
                Category(138, "وسایل نوزاد", "https://images.unsplash.com/photo-1519689680058-324335c77eba?w=400"),
                Category(139, "کالسکه", "https://images.unsplash.com/photo-1591348278863-a8fb3889e8c8?w=400"),
                Category(140, "صندلی کودک", "https://images.unsplash.com/photo-1591348278863-a8fb3889e8c8?w=400"),
                Category(141, "مراقبت کودک", "https://images.unsplash.com/photo-1608248543803-ba4f8c70ae0b?w=400"),
                Category(142, "وسایل مدرسه", "https://images.unsplash.com/photo-1503454537195-1dcabb73ffb9?w=400"),
                Category(143, "دوچرخه کودک", "https://images.unsplash.com/photo-1507035895480-2b7d9b1e1b4a?w=400")
            )
        )
    )
}
