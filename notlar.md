Kotlin_Öğrenimi

// ->  yorum satırı yapmak için vardır 
println() -> birşeyleri  yazdırmak için vardır.

//kotlinde veri tipleri ve değişkenler//

var = varible değişken tanımlamak için kullanılır örneğin 
var x = 10 
var = var değişken tanımlarken sabit bir sınıfı seçmez string te tanımlayabilirsin tam sayıda

val = value yani sonradan değerini değiştirmeyeceğin bir veri için kullanılır yani val x = 10
x = 30
val = burada hata alırız val değişken tanımlandığında bunun sonradan değişmeyeceğini bilerek tanımlar var da bu durum yoktur.

val = değişkeninde  içeriği değiştiremesekte şu şekilde elbette kullanabiliriz

val d = 10

println(d*20) --> çıktı 200 bu şekilde de işlevsel kullanabiliriz

bir kere değişkeni tanımladığınızda birdaha tanımlamanıza gerek yoktur örneğin
var x = 10                      var x = 10
             olması gereken -->
var x = 30                      x = 30
yani burada  olmama nedeni karışıklık olması değişkenin değeri değişirken var ı tekrar kullanmamıza gerek yok
