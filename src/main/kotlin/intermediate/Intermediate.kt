package intermediate

// Kotlin Practice Exercises — Part II, Kotlin Intermediate (Lecture 3)
// Every exercise is its own function; main() at the bottom runs them all in order.

fun section(title: String) = println("\n===== $title =====")

// ---------------------------------------------------------------------------
// 10. Extension functions
// ---------------------------------------------------------------------------

/** 10.1 Uppercase + "!!!". */
fun String.shout(): String = uppercase() + "!!!"

fun ex10_1() {
    section("10.1 String.shout()")
    println("hello".shout())           // HELLO!!!
    println("kotlin is fun".shout())   // KOTLIN IS FUN!!!
}

/** 10.2 A number is prime if it is >= 2 and has no divisor between 2 and its square root. */
fun Int.isPrime(): Boolean {
    if (this < 2) return false
    var divisor = 2
    while (divisor * divisor <= this) {
        if (this % divisor == 0) return false
        divisor++
    }
    return true
}

fun ex10_2() {
    section("10.2 Int.isPrime()")
    for (n in 2..20) {
        if (n.isPrime()) println(n)    // 2 3 5 7 11 13 17 19
    }
}

// ---------------------------------------------------------------------------
// 11. Scope functions — let, apply, run, also, with
// ---------------------------------------------------------------------------

/** Mutable Book used by 11.2–11.4; the defaults give it a no-arg constructor. */
class Book(var title: String = "", var author: String = "", var pages: Int = 0) {
    override fun toString() = "Book(title=$title, author=$author, pages=$pages)"
}

/** 11.1 let runs only when the value is not null. */
fun ex11_1() {
    section("11.1 Safe print with let")
    var maybeName: String? = "Amin"
    maybeName?.let { println(it.uppercase()) }    // AMIN

    maybeName = null
    maybeName?.let { println(it.uppercase()) }    // prints nothing
}

/** 11.2 apply configures the object (as `this`) and returns it. */
fun ex11_2() {
    section("11.2 Configure with apply")
    val book = Book().apply {
        title = "Kotlin in Action"
        author = "Dmitry Jemerov"
        pages = 360
    }
    println(book)
}

/** 11.3 also runs a side effect (object as `it`) and returns the object itself. */
fun ex11_3() {
    section("11.3 Log creation with also")
    val book: Book = Book("Atomic Habits", "James Clear", 320).also {
        println("Created book: ${it.title}")
    }
    println("Still a Book: $book")
}

/** 11.4 Same task (build a Book, set pages to 400, print its title) three ways. */
fun ex11_4() {
    section("11.4 let vs. apply vs. also")

    // let: object is `it`, returns the LAMBDA RESULT, so we must return `it` ourselves.
    val withLet = Book("Clean Code", "Robert Martin", 0).let {
        it.pages = 400
        println("let:   ${it.title}")
        it
    }

    // apply: object is `this`, returns the object -> no qualifier, nothing to return.
    val withApply = Book("Clean Code", "Robert Martin", 0).apply {
        pages = 400
    }
    println("apply: ${withApply.title}")

    // also: object is `it`, returns the object -> meant for side effects like logging.
    val withAlso = Book("Clean Code", "Robert Martin", 0).also {
        it.pages = 400
        println("also:  ${it.title}")
    }

    println("pages: ${withLet.pages}, ${withApply.pages}, ${withAlso.pages}")

    // Reads best: apply. Setting properties right after construction is exactly what it is
    // for: no `it.` prefix, and it returns the configured object, so no extra `it` line as in let.
}

// ---------------------------------------------------------------------------
// 12. Lambda expressions with receiver
// ---------------------------------------------------------------------------

/** 12.1 Inside `action`, `this` is the StringBuilder, so append() needs no qualifier. */
fun buildGreeting(action: StringBuilder.() -> Unit): String {
    val builder = StringBuilder()
    builder.action()
    return builder.toString()
}

fun ex12_1() {
    section("12.1 buildGreeting with StringBuilder receiver")
    val greeting = buildGreeting {
        append("Hello, ")
        append("class! ")
        append("Welcome to Kotlin ")
        append(2)
        append(".")
    }
    println(greeting)   // Hello, class! Welcome to Kotlin 2.
}

// ---------------------------------------------------------------------------
// 13. Classes and interfaces
// (13.1 and 13.2 both define Shape/Circle/Rectangle, so each lives in its own object.)
// ---------------------------------------------------------------------------

/** 13.1 Abstract class version. */
object Ex13_1 {
    abstract class Shape {
        abstract fun area(): Double
        fun describe(): String = "This shape has an area of ${"%.2f".format(area())}"
    }

    class Circle(val radius: Double) : Shape() {
        override fun area(): Double = Math.PI * radius * radius
    }

    class Rectangle(val width: Double, val height: Double) : Shape() {
        override fun area(): Double = width * height
    }

    fun run() {
        section("13.1 Shape hierarchy with an abstract class")
        val shapes: List<Shape> = listOf(Circle(2.0), Rectangle(3.0, 4.0))
        shapes.forEach { println(it.describe()) }
        // Shape()  // Error: cannot create an instance of an abstract class
    }
}

/** 13.2 Interface version. */
object Ex13_2 {
    interface Shape {
        fun area(): Double
        fun describe(): String = "This shape has an area of ${"%.2f".format(area())}"   // default method
    }

    class Circle(val radius: Double) : Shape {          // no () after Shape: interfaces have no constructor
        override fun area(): Double = Math.PI * radius * radius
    }

    class Rectangle(val width: Double, val height: Double) : Shape {
        override fun area(): Double = width * height
    }

    // What we LOST compared to the abstract class:
    //   - an interface has no constructor and cannot hold state (no backing fields),
    //     so Shape can't store e.g. a `name` or a `color` for its subclasses;
    //   - describe() can now be overridden by any implementer (interface members are open).
    // What we GAINED:
    //   - a class can implement many interfaces but extend only one class, so Circle could
    //     also be Comparable, Drawable, etc., and still extend some other base class.

    fun run() {
        section("13.2 Same hierarchy with an interface")
        val shapes: List<Shape> = listOf(Circle(2.0), Rectangle(3.0, 4.0))
        shapes.forEach { println(it.describe()) }
    }
}

// ---------------------------------------------------------------------------
// 14. Objects — declarations, companion objects
// ---------------------------------------------------------------------------

/** 14.1 A singleton: created lazily on first access, never with a constructor call. */
object AppConfig {
    val appName = "GradeBook"
    var isDebug = false

    fun toggleDebug() {
        isDebug = !isDebug
    }
}

fun ex14_1() {
    section("14.1 AppConfig singleton")
    println("App: ${AppConfig.appName}, debug: ${AppConfig.isDebug}")
    AppConfig.toggleDebug()
    println("After toggle, debug: ${AppConfig.isDebug}")
    AppConfig.toggleDebug()
    println("After second toggle, debug: ${AppConfig.isDebug}")
}

/** 14.2 Companion-object factory. The private constructor forces callers to use create(). */
class User private constructor(val name: String) {
    companion object {
        fun create(name: String): User = User(name)
    }
}

fun ex14_2() {
    section("14.2 Companion object factory")
    val user = User.create("Amin")
    println("Created user: ${user.name}")
    // User("Amin")  // Error: cannot access '<init>': it is private in 'User'
}

// ---------------------------------------------------------------------------
// 15. Open and special classes
// ---------------------------------------------------------------------------

/** 15.1 Classes are final by default; `open` allows subclassing and overriding. */
open class Vehicle(val make: String, val model: String) {
    open fun honk(): String = "Beep!"
}

class Car(make: String, model: String, val numberOfDoors: Int) : Vehicle(make, model) {
    override fun honk(): String = "Honk honk!"
}

fun ex15_1() {
    section("15.1 Vehicle -> Car")
    val vehicle = Vehicle("Isuzu", "Bus")
    val car = Car("Chevrolet", "Cobalt", 4)

    println("${vehicle.make} ${vehicle.model}: ${vehicle.honk()}")
    println("${car.make} ${car.model} (${car.numberOfDoors} doors): ${car.honk()}")

    val asVehicle: Vehicle = car
    println("Car stored as a Vehicle still says: ${asVehicle.honk()}")   // polymorphism
}

// ---------------------------------------------------------------------------

fun main() {
    ex10_1(); ex10_2()
    ex11_1(); ex11_2(); ex11_3(); ex11_4()
    ex12_1()
    Ex13_1.run(); Ex13_2.run()
    ex14_1(); ex14_2()
    ex15_1()
}
