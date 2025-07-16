package com.example.myapplication

/*fun main() {
    println("Hello World")
}*/
    fun main(args : Array<String>) {
        println("Hello World")
    //many println can be added in a main function
    println("im mamun ur rashid")
    println("this is rashid")
    //can also print numbers and perform calculation
    println(10+2)


    //variables
    var variable1=100
    var variable2="rashid"
    println(variable1)
    println(variable2)

    // variable type
    var name="rashid"
    //val number=099555 error  numbers starting with 0 are treated as octal literals in older JVM languages bcz Kotlin doesn’t support octal
    val number=9955 // its right
    println(name)
    println(number)

    // specify type
    var name2: String = "John"
    val number2:Int=1245
    println(name2)
    println(number2)

    //  "val" cant be change/reassigned

    //"var can be change / reassign"

    var name3="rashid"
name3="john"
    println(name3)
//The val keyword is useful when you want a variable to always store the same value, like PI (3.14159...):

//Display Variables
    val name4=" king"
    println("my name is "+name4)

    val firstName="mamun"
    val lastName=" rashid"
    val fullName=firstName+lastName
    println(fullName)
    val name5:String="rashid"
    val number5:Int=3455
    val letter:Char='d' //letter will be with this ''
    val double:Double=50.55
    val secondDouble:Float=5254.45f // if write float must add f after the float number
    val booleanA:Boolean=true

    var txt="Hello World"
    println(txt[1])

    println(txt[4])

    var txt2="dghdklghdkghdkghdigfhdkghkg"

    println("total length  "+txt2.length)
    }

