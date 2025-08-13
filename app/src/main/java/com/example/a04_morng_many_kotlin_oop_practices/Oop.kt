
//1==============OOP Overview
open class Person(val name:String){
    open fun me(){
        println("My name is $name")
    }
}
class Employee(name: String):Person(name){
    override fun me(){
        println("Hello $name")
    }
}
fun main(){
    val person=Person("Many")
    person.me()
    val emp=Employee("Symorn")
    emp.me()
}

//2==========Kotlin Class/Object
//class Book(val title: String, val author: String, val age: Int){
//    init {
//        require(title.isNotBlank()){"Title cannot blank"}
//        require(author.isNotBlank()){"Auth cannot black"}
//        require(age>=0){"Age cannot negetive"}
//    }
//}
//fun main(){
//    val bookInformation =Book("Spring day","Oggy",20)
//    println("The book ${bookInformation.title} by ${bookInformation.author} age${bookInformation.age}")
//}

//3====Getter and Setter
//class Student {
//    var grade: Int = 0
//        set(value) {
//            field = if (value in 0..100) value else 0
//        }
//    val pass: Boolean
//        get() = grade >= 60
//}
//fun main() {
//    val student = Student()
//    student.grade = 59
//    println("Grade: ${student.grade}, Passed: ${student.pass}")
//    student.grade = 100
//    println("Grade: ${student.grade}, Passed: ${student.pass}")
//    student.grade = 80
//    println("Grade: ${student.grade}, Passed: ${student.pass}")
//    student.grade = 60
//    println("Grade: ${student.grade}, Passed: ${student.pass}")
//}

//4=======Kotlin Data Class
//data class Product(val id: Int, val price: Double)
//fun main() {
//    val originalProduct = Product(id = 1, price = 25.50)
//    println("Original Product: id=${originalProduct.id}, price=${originalProduct.price}")
//    val discountProduct = originalProduct.copy(price = 19.99)
//    println("Discount Product: id=${discountProduct.id}, price=${discountProduct.price}")
//}

//5=======Kotlin Sealed Classes

//sealed class Result {
//    data class Success(val value: String) : Result()
//    data class Error(val message: String) : Result()
//}
//fun results(result: Result) {
//    when (result) {
//        is Result.Success -> println("Success: ${result.value}")
//        is Result.Error -> println("Error: ${result.message}")
//    }
//}
//fun main() {
//    val successResult = Result.Success("Success Data")
//    results(successResult)
//    val errorResult = Result.Error("Error Data")
//    results(errorResult)
//}

//6=====Enum Classes
//enum class Day(val isHoliday: Boolean) {
//    MONDAY(false),
//    TUESDAY(false),
//    WEDNESDAY(false),
//    THURSDAY(false),
//    FRIDAY(false),
//    SATURDAY(true),
//    SUNDAY(true);
//    companion object {
//        fun countHolidays(days: List<Day>): Int {
//            return days.count { it.isHoliday }
//        }
//    }
//}
//fun main() {
//    val weekDays = listOf(
//        Day.MONDAY, Day.TUESDAY, Day.WEDNESDAY,
//        Day.THURSDAY, Day.FRIDAY, Day.SATURDAY, Day.SUNDAY
//    )
//    val holidaysCount = Day.countHolidays(weekDays)
//    println("Number of holidays : $holidaysCount")
//}

//7========Visibility Modifiers
//class BankAccount(private var balance: Double) {
//    fun deposit(amount: Double) {
//        if (amount > 0) {
//            balance += amount
//            println("Deposited:$amount - New balance:$balance")
//        } else {
//            println("Deposit amount must be positive")
//        }
//    }
//    fun withdraw(amount: Double) {
//        if (amount > balance) {
//            println("Error: Withdrawal amount exceeds balance")
//        } else if (amount <= 0) {
//            println("Withdrawal amount must be positive")
//        } else {
//            balance -= amount
//            println("Withdrew: $amount - New balance: $balance")
//        }
//    }
//}
//open class Vehicle(protected var speed: Int = 0)
//class Car : Vehicle() {
//    fun increaseSpeed(amount: Int) {
//        if (amount <= 0) {
//            println("Increase amount must be positive")
//            return
//        }
//        speed += amount
//        if (speed > 120) speed = 120
//        println("Current speed: $speed km/h")
//    }
//}
//fun main() {
//    val account = BankAccount(200.0)
//    account.deposit(10.0)
//    account.withdraw(20.0)
//    println("-----")
//    val myCar = Car()
//    myCar.increaseSpeed(200)
//}



//8===========Inheritance
//open class Animal(val name: String) {
//    var soundCount: Int = 0
//        protected set
//    open fun speak() {
//        println("$name makes a sound")
//        soundCount++
//    }
//}
//class Dog(name: String) : Animal(name) {
//    override fun speak() {
//        super.speak()
//        if (soundCount % 2 == 1) {
//            println("$name says Woof!")
//        } else {
//            println("$name is silent this time.")
//        }
//    }
//}
//fun main() {
//    val animals: List<Animal> = listOf(
//        Animal("Oggy"),
//        Dog("Jerry"),
//        Animal("Lala"),
//        Dog("Eggy")
//    )
//    for (animal in animals) {
//        animal.speak()
//        println("Name: ${animal.name}")
//        println("Type: ${animal::class.simpleName}")
//        println("soundCount: ${animal.soundCount}")
//        if (animal is Dog) {
//            println("This animal is a dog")
//        }
//    }
//}
