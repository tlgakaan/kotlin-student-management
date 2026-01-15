package com.example.kotlinstudentmanagement

fun main(){
    /*
     StudentGradeSystem
     ------------------
     Bu dosya Kotlin Collections ve kontrol yapılarını
     gerçek hayata yakın bir senaryo ile uygulamak için yazılmıştır.

     Kullanılan konular:
     - Map (öğrenci numarası - not eşleştirme)
     - filter ile geçen öğrencileri ayırma
     - when ile harf notu hesaplama
     - String template kullanımı
    */
    var ogrenciIsim = hashMapOf<Int, String>(1 to "Kaan", 2 to "Ahmet", 3 to "Mehmet", 4 to "Caner", 5 to "Kaan", 6 to "Mehmet");
    var  ogrenciNot = hashMapOf<Int,Int>(1 to 85, 2 to 90, 3 to 45, 4 to 50, 5 to 35, 6 to 62)

    println("----------Öğrenciler----------")

    ogrenciIsim.forEach {
        println("Öğrenci $it")
    }

    println("----------Harf Notları---------")
    //harf notları

    ogrenciNot.forEach {
        when(it.value){
            in 90..100 -> println("${it.key} numaralı ${ogrenciIsim[it.key]} adlı öğrenci ${it.value} notuyla A aldı.")
            in 75 .. 89 -> println("${it.key} numaralı ${ogrenciIsim[it.key]} adlı öğrenci ${it.value} notuyla B aldı.")
            in 60.. 74 -> println("${it.key} numaralı ${ogrenciIsim[it.key]} adlı öğrenci ${it.value} notuyla C aldı.")
            in 50..59  -> println("${it.key} numaralı ${ogrenciIsim[it.key]} adlı öğrenci ${it.value} notuyla D aldı.")
            else -> println("${it.key} numaralı " +
                    "${ogrenciIsim[it.key]} adlı öğrenci ${it.value} notuyla F aldı.")
        }
    }

    println("----------Dersi Geçen Öğrenciler---------")
    //50 ve üzeri not alanları filtreleme
    var filtreliNot = ogrenciNot.filter { it.value >= 50 }

    filtreliNot.forEach {
        println("${it.key} numaralı ${ogrenciIsim[it.key]} adlı öğrenci dersi ${ogrenciNot[it.key]} geçti")
    }

}