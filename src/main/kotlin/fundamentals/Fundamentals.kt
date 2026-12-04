package fundamentals

// Kotlin Practice Exercises — Fundamentals (Lecture 2)
// Every exercise is its own function; main() at the bottom runs them all in order.

fun section(title: String) = println("\n===== $title =====")

// ---------------------------------------------------------------------------
// 1. Variables — val and var
// ---------------------------------------------------------------------------

/** 1.1 Sensor log: the city never changes (val), the temperature does (var). */
fun ex1_1() {
    section("1.1 Sensor log")
    val city: String = "Tashkent"
    var temperature: Double = 18.5
    println("City: $city, temperature: $temperature")

    temperature = 19.2                 // OK: var can be reassigned
    println("City: $city, temperature: $temperature")

    // city = "Samarkand"
    // Error: 'val' cannot be reassigned.
    // (Older compilers word it: "Val cannot be reassigned")
}

/** 1.2 Vending machine: price is fixed (val), stock and total change (var). */
fun ex1_2() {
    section("1.2 Vending machine")
    val price = 3000
    var stock = 10
    var totalCollected = 0

    for (purchase in 1..3) {
        stock -= 1
        totalCollected += price
        println("After purchase $purchase -> stock: $stock, total collected: $totalCollected")
    }
    println("Grand total collected: $totalCollected")
}

// ---------------------------------------------------------------------------
// 2. String templates & triple-quoted strings
// ---------------------------------------------------------------------------

/** 2.1 Order confirmation. */
fun ex2_1() {
    section("2.1 Order confirmation")
    val customer = "Diyor"
    val total = 145000

    println("Hi $customer, your order of $total so'm is confirmed.")
    println("Free delivery: ${if (total >= 100000) "yes" else "no"}")
}

/** 2.2 Printable receipt: one raw string, quotes and a literal $ without backslashes. */
fun printReceipt(item: String, price: Int) {
    val receipt = """
        Item: "$item"
        Price: ${'$'}$price
        Thank you for your purchase!
    """.trimIndent()
    println(receipt)
}

fun ex2_2() {
    section("2.2 Printable receipt")
    printReceipt("Cappuccino", 4)
    println()
    printReceipt("Croissant", 3)
}

// ---------------------------------------------------------------------------
// 3. Basic types & type inference
// ---------------------------------------------------------------------------

/** 3.1 Predict the output. Answers are in the comments; the program prints the real ones. */
fun ex3_1() {
    section("3.1 Predict the output")
    // a) 9 / 4       -> 2     Int    (integer division drops the fraction)
    // b) 9.0 / 4     -> 2.25  Double (one Double operand makes the result Double)
    // c) 9 % 4       -> 1     Int    (remainder)
    // d) 9 / 4.0     -> 2.25  Double
    // e) 2 + 3 * 5   -> 17    Int    (* before +)
    // f) (2 + 3) * 5 -> 25    Int    (parentheses first)
    val a = 9 / 4
    val b = 9.0 / 4
    val c = 9 % 4
    val d = 9 / 4.0
    val e = 2 + 3 * 5
    val f = (2 + 3) * 5
    println("a) 9 / 4       = $a (${a::class.simpleName})")
    println("b) 9.0 / 4     = $b (${b::class.simpleName})")
    println("c) 9 % 4       = $c (${c::class.simpleName})")
    println("d) 9 / 4.0     = $d (${d::class.simpleName})")
    println("e) 2 + 3 * 5   = $e (${e::class.simpleName})")
    println("f) (2 + 3) * 5 = $f (${f::class.simpleName})")
}

// ---------------------------------------------------------------------------
// 4. Collections — List, Set, Map
// ---------------------------------------------------------------------------

/** 4.1 Playlist: read-only default list vs. a MutableList the user can change. */
fun ex4_1() {
    section("4.1 Playlist")
    val defaultPlaylist = listOf("Bohemian Rhapsody", "Imagine", "Hotel California", "Yesterday", "Hey Jude")
    // defaultPlaylist.add("Wonderwall")
    // Error: Unresolved reference 'add'.
    // (List is read-only and has no add(); only MutableList does.)
    println("Default playlist: $defaultPlaylist")

    val likedSongs = mutableListOf<String>()
    likedSongs.add("Imagine")
    likedSongs.add("Wonderwall")
    likedSongs.add("Hey Jude")
    println("Liked songs: $likedSongs")
}

/** 4.2 Café menu: print every entry, the total, the cheapest and the priciest item. */
fun ex4_2() {
    section("4.2 Café menu")
    val menu: Map<String, Int> = mapOf(
        "Espresso" to 12000,
        "Latte" to 18000,
        "Tea" to 8000,
        "Cheesecake" to 25000,
    )

    for ((name, price) in menu) {
        println("$name costs $price")
    }
    println("Total value of the menu: ${menu.values.sum()}")

    val cheapest = menu.minBy { it.value }
    val priciest = menu.maxBy { it.value }
    println("Cheapest: ${cheapest.key} (${cheapest.value})")
    println("Most expensive: ${priciest.key} (${priciest.value})")
}

/** 4.3 Attendance: List with duplicates -> Set -> Map<String, Boolean>. */
fun ex4_3() {
    section("4.3 Attendance from a sign-in sheet")
    val signIns = listOf("Aziz", "Nodira", "Aziz", "Bekzod", "Nodira", "Malika")

    val uniqueStudents: Set<String> = signIns.toSet()
    val attendance: Map<String, Boolean> = uniqueStudents.associateWith { true }

    println("Attendance: $attendance")
    println("Unique students present: ${attendance.size}")
}

// ---------------------------------------------------------------------------
// 5. Control flow
// ---------------------------------------------------------------------------

/** 5.1 The if-else-if chain rewritten as a when expression. */
fun letterGrade(score: Int): String = when {
    score >= 90 -> "A"
    score >= 80 -> "B"
    score >= 70 -> "C"
    score >= 60 -> "D"
    else -> "F"
}

fun ex5_1() {
    section("5.1 Grades: if-chain to when")
    for (score in listOf(95, 85, 75, 65, 40)) {
        println("$score -> ${letterGrade(score)}")
    }
}

/** 5.2 Launch countdown: 25 down to 0 in steps of 5. */
fun ex5_2() {
    section("5.2 Launch countdown")
    for (i in 25 downTo 0 step 5) {
        println(i)
    }
    println("Liftoff!")
}

/** 5.3 PIN entry with a while loop and an index. */
fun ex5_3() {
    section("5.3 PIN entry with limited tries")
    val attempts = listOf(1111, 4321, 9999)
    val correctPin = 4321

    var index = 0
    var unlocked = false
    while (index < attempts.size && !unlocked) {
        val attempt = attempts[index]
        if (attempt == correctPin) {
            unlocked = true
        } else {
            println("Wrong PIN: $attempt")
        }
        index++
    }
    println(if (unlocked) "Card unlocked" else "Card locked")

    // Why not do-while? A do-while runs its body once BEFORE checking the condition.
    // With an empty attempts list it would still execute attempts[0] and crash with
    // an IndexOutOfBoundsException. The while loop checks `index < attempts.size`
    // first, so an empty list just skips the loop and the card stays locked.
}

/** 5.4 FizzBuzz with when. The 15 check must come first, or it would never be reached. */
fun ex5_4() {
    section("5.4 FizzBuzz")
    for (n in 1..30) {
        val output = when {
            n % 15 == 0 -> "FizzBuzz"
            n % 3 == 0 -> "Fizz"
            n % 5 == 0 -> "Buzz"
            else -> n.toString()
        }
        println(output)
    }
}

// ---------------------------------------------------------------------------
// 6. Functions
// ---------------------------------------------------------------------------

/** 6.1 Default argument. */
fun notify(message: String, channel: String = "Email"): String = "[$channel] $message"

fun ex6_1() {
    section("6.1 Notification with a default channel")
    println(notify("Your order has shipped"))                               // only the message
    println(notify("Your order has shipped", "SMS"))                        // both, positional
    println(notify(channel = "Push", message = "Your order has shipped"))   // both, named, reversed
}

/** 6.2 Single-expression function. */
fun absoluteValue(x: Int): Int = if (x < 0) -x else x

fun ex6_2() {
    section("6.2 Single-expression conversion")
    println("absoluteValue(-7) = ${absoluteValue(-7)}")
    println("absoluteValue(5)  = ${absoluteValue(5)}")
}

/** 6.3 Filtering with a lambda. */
fun isPassing(score: Int): Boolean = score >= 60

fun ex6_3() {
    section("6.3 Filtering with a lambda")
    val scores = listOf(45, 60, 82, 59, 91, 60, 33)
    println("Passing scores: ${scores.filter { isPassing(it) }}")
    // Same thing with a function reference:
    println("Passing scores: ${scores.filter(::isPassing)}")
}

/** 6.4 Digit sum with % and integer division, no strings. */
fun digitSum(n: Int): Int {
    var remaining = n
    var sum = 0
    while (remaining > 0) {
        sum += remaining % 10   // last digit
        remaining /= 10         // drop the last digit
    }
    return sum
}

fun ex6_4() {
    section("6.4 Digit sum")
    println("digitSum(1234) = ${digitSum(1234)}")   // 10
    println("digitSum(507)  = ${digitSum(507)}")    // 12
}

// ---------------------------------------------------------------------------
// 7. Classes
// (7.1 and 7.2 both define "Book", so each lives inside its own object.)
// ---------------------------------------------------------------------------

/** 7.1 A regular class with read-only properties. */
object Ex7_1 {
    class Book(val title: String, val author: String, val pages: Int)

    fun run() {
        section("7.1 Model a Book")
        val book1 = Book("Atomic Habits", "James Clear", 320)
        val book2 = Book("Kotlin in Action", "Dmitry Jemerov", 360)
        println("${book1.title} by ${book1.author}")
        println("${book2.title} by ${book2.author}")
    }
}

/** 7.2 The same Book as a data class: toString, equals and copy for free. */
object Ex7_2 {
    data class Book(val title: String, val author: String, val pages: Int)

    fun run() {
        section("7.2 Book as a data class")
        val book1 = Book("Atomic Habits", "James Clear", 320)
        val book2 = Book("Atomic Habits", "James Clear", 320)
        val newEdition = book1.copy(pages = 352)

        println(book1)                         // Book(title=Atomic Habits, author=James Clear, pages=320)
        println("book1 == book2: ${book1 == book2}")   // true: compares property values
        println(newEdition)
    }
}

/** 7.3 A class with a member function. */
class Student(val name: String, val grades: List<Int>) {
    fun average(): Double = if (grades.isEmpty()) 0.0 else grades.sum().toDouble() / grades.size
}

fun ex7_3() {
    section("7.3 Student average")
    val students = listOf(
        Student("Amina", listOf(85, 90, 78)),
        Student("Diyor", listOf(60, 72, 68, 74)),
    )
    for (student in students) {
        println("${student.name}: ${"%.2f".format(student.average())}")
    }
}

// ---------------------------------------------------------------------------
// 8. Null safety
// ---------------------------------------------------------------------------

/** 8.1 Safe call + Elvis. */
fun ex8_1() {
    section("8.1 Safe length with a default")
    var nickname: String? = null
    println("Length: ${nickname?.length ?: 0}")   // 0

    nickname = "Shokh"
    println("Length: ${nickname?.length ?: 0}")   // 5
}

/** 8.2 Version 1: explicit null and length check. */
fun describeString(maybeString: String?): String {
    if (maybeString == null || maybeString.length == 0) {
        return "empty or null"
    }
    return maybeString
}

/** 8.2 Version 2: Elvis operator. */
fun describeStringElvis(maybeString: String?): String =
    maybeString?.takeIf { it.isNotEmpty() } ?: "empty or null"

fun ex8_2() {
    section("8.2 describeString, two ways")
    for (input in listOf(null, "", "Hello")) {
        println("input=${if (input == null) "null" else "\"$input\""} -> " +
            "v1: ${describeString(input)}, v2: ${describeStringElvis(input)}")
    }
}

/** 8.3 First non-null reading without a manual loop. */
fun ex8_3() {
    section("8.3 First valid reading")
    val readings: List<String?> = listOf(null, null, "23.5", "19.1", null)
    println(readings.firstOrNull { it != null } ?: "No data")      // 23.5

    val allMissing: List<String?> = listOf(null, null)
    println(allMissing.firstOrNull { it != null } ?: "No data")    // No data
}

// ---------------------------------------------------------------------------
// 9. Naming conventions
// ---------------------------------------------------------------------------

// The idiomatic versions, declared for real:
const val MAX_RETRIES = 3                // constant      (was MAX-RETRIES)
const val PI = 3.14159                   // constant      (was PI_value)
const val DEFAULT_TIMEOUT = 30_000       // constant      (was DEFAULT-TIMEOUT)

class Circle(val radius: Double)         // class         (was circle)

fun getUserName(): String = "shokh"      // function      (was get_user_name)

fun ex9_1() {
    section("9.1 Rename to idiomatic Kotlin")
    val userName = getUserName()          // variable      (was user_name)
    val isLoggedIn = true                 // variable      (was is_logged_in)

    println(
        """
        user_name       -> variable -> userName        (camelCase)
        MAX-RETRIES     -> constant -> MAX_RETRIES     (SCREAMING_SNAKE_CASE, '-' is not allowed)
        get_user_name   -> function -> getUserName()   (camelCase)
        circle          -> class    -> Circle          (PascalCase)
        PI_value        -> constant -> PI              (SCREAMING_SNAKE_CASE)
        is_logged_in    -> variable -> isLoggedIn      (camelCase, boolean starts with is)
        DEFAULT-TIMEOUT -> constant -> DEFAULT_TIMEOUT (SCREAMING_SNAKE_CASE)
        """.trimIndent()
    )
    println("Demo: $userName, $isLoggedIn, $MAX_RETRIES, $PI, $DEFAULT_TIMEOUT, r=${Circle(1.0).radius}")
}

// ---------------------------------------------------------------------------

fun main() {
    ex1_1(); ex1_2()
    ex2_1(); ex2_2()
    ex3_1()
    ex4_1(); ex4_2(); ex4_3()
    ex5_1(); ex5_2(); ex5_3(); ex5_4()
    ex6_1(); ex6_2(); ex6_3(); ex6_4()
    Ex7_1.run(); Ex7_2.run(); ex7_3()
    ex8_1(); ex8_2(); ex8_3()
    ex9_1()
}
