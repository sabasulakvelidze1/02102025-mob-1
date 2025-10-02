package com.example.myapplication

fun main(){
    val p1 = Person("vako",1)
    p1.name = "nika"
    p1.book = "Harry Potter"
    println(p1.reads())

    val s1 = Student("saba", 2, 20, 3.45)
    s1.book = "vefxistyaosani"
    val cvladi = s1.reads()
    println(cvladi)

    println(p1)

    val p2 = Person("nia", 30)
    val p3 = Person("nia", 30)
    println(p2 == p3)
    println(p2.equals(p3))
}

open class Person(var name:String, protected var id:Int):Rame, Any(){
//    val name = ""
//    val id = 0
    var book = ""

    open fun study(a:Int):Boolean{
        return false
    }

    override fun plays() {

    }

    override fun reads(): String {
        return "book: $book"
    }

    override fun toString(): String {
        return "name=$name, \nid: $id"
    }

//    a.equals(b)
    override fun equals(other: Any?): Boolean {
        if(other is Person){
            if (id == other.id){
                return true
            }
        }
        return false
    }
}

class Student(name:String,id:Int, val age:Int, val gpa:Double):Person(name,id){
//    val age = 0
    override fun study(a: Int): Boolean {
    if (id == 1){
        id++
    }
    return true
    }

    override fun reads(): String {
        return "${ super.reads() } , new book "
    }
}

interface Rame{
    fun plays()
    fun reads():String
}