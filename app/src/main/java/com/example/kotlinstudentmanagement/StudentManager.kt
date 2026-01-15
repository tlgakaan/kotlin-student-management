package com.example.kotlinstudentmanagement

fun main(){
    /*
 StudentManager
 ---------------
 Bu dosya Kotlin temel konularını pekiştirmek amacıyla oluşturulmuştur.

 Kullanılan yapılar:
 - ArrayList
 - HashSet
 - HashMap
 - forEach
 - filter
 - when
*/
    var ogrenciIsımleri = arrayListOf<String>("Tolga","Kaan","Ahmet","Mehmet","Mehmet","Ahmet","Ayşe","Fatma")

    //Aynı isimleri filtreleme
    var ogrenciIsimleriTek = ogrenciIsımleri.toSet()
    println("---------Öğrenciler----------------")
    //öğrenciler
    for(i in ogrenciIsimleriTek){
        println(i)
    }
    //öğrenci numarası | öğrencinin notu
    var ogrenciNoandNot = hashMapOf<Int,Int>(1 to 45, 2 to 58, 3 to 88, 4 to 30, 5 to 95, 6 to 100 )

    println("---------Harf Notları---------------")
    //Öğrenci Harf Notları
    ogrenciNoandNot.forEach {
        when(it.value){
            in 90..100 -> println(" ${it.key} numaralı öğrencinin harf notu : A")
            in 75..89 -> println(" ${it.key} numaralı öğrencinin harf notu : B")
            in 60..74 -> println(" ${it.key} numaralı öğrencinin harf notu : C")
            in 50 .. 59 -> println(" ${it.key} numaralı öğrencinin harf notu : D")
            else -> println(" ${it.key} numaralı öğrencinin harf notu : F")
        }
    }
    println("---------------Geçen Öğrenciler--------------------")
    // 50 ve üzeri dersi geçen öğrenciler
    var gecenogrenciler = ogrenciNoandNot.filter { it.value >= 50 }

    gecenogrenciler.forEach {
        println("${it.key} numaralı öğrenci ${it.value} notu ile dersi geçmiştir.")
    }
}