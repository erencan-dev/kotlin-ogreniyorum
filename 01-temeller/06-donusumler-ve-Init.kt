fun main(){
    val str : String
    //str.uppercase() hata alırız şuanda str değeri şuanda içinde bir  veri yok yani işlem yapılamaz 
    str = "erencan"//initalize,init,initialization değer atanan zamana denir
    
    //Tür dönüşümü
    val yas = "15"
    val yasInt = yas.toInt()// yas değişkenini toInt metodu ile integer yaptım ve yasInt değişkenine atadım bu sonucu değişkene atama olayı mantıklı ise yapılmalıdır örneğin adam 15 değilde on beş olarak yazabilirdi.

    println(yasInt*20)
    println(yas.toInt())
}