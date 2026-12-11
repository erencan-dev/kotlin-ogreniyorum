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

//İnteger sayı türleri 
bunlar bellekte ne kadar veri ayırabileceğinizi belirler küçükten büyüğe şu şekilde sıralanır 

Tür              Boyut (bit)           Minimum değer                    Maksimum değer
Byte             8                     -128                               127

Short            16                    -32768	                           32767

Int              32                    -2.147.483.648 (-2 31 )            2.147.483.647 (2³¹ - 1)
	
Long             64                    -9,223,372,036,854,775,808 (-2 63 )  9.223.372.036.854.775.807 (2 63 - 1)

bizim yazdığımız tüm sayı değişkenleri ınteger olarak  ayarlar buradaki sebeb şudur yazılımcı byte kadar az veri değil long kadarda çok veriyi ram den ayırmasındansa ınt değerinin yazılımcıya yetebileceğini düşünmüşler -2 milyardan +2 milyarlık bir veri boşluğudur yazdığımız örneğin

var x = 10 --> bunun type ınt dir type değiştirme yapabiliriz elbette yazdığım tüm type seçeneklerini kullanarak ramde tutulacak veriyi sınırlandırabiliriz

yazılımcı istediği ınteger tipini seçebilir bunuda : ile tanımlayarak yapabilir oda şöyle oluyor

var x : Byte = 10 --> artık type byte oldu bu tür type nı belirterek yaptığımız değişkenlere explicit denir bu şudur direkt bilgisayara sen söylüyorsun verinin tipini bunun 

bir diğeri ise implicit yani bilgisayar senin veri türünü tanımlıyor oda şu şekilde
var x = 20 --> type ınt olarak atayacaktır veri türünü bilgisayar belirliyecektir  

//not : burada şöyle düşünebiliriz 64 bit ve 9milyar veri sığdırabileceğimiz için her değişkene long anımlar geçerim diye düşünebilirsiniz ancak bu doğru bir kullanım değildir bu Ram bellekte boştan yere alan kaplamak demektir boşu boşuna programımızı büyütmüş oluruz

var ornByte : Byte = 10
var ornShort : Short = 20 
println(ornByte * ornShort) --> burada oluşan şey iki farklı integer veri tipinin çarpılması burada herhangi bir karışıklık yoktur bu sadece tanımlamasını ve en fazla tutabileceği rakamı değiştirir ama başka bir durumu değiştirmez 

//Değişken İsimlendirmeleri

snake_case --> val kullanıcı_yasi

camelCase --> val kullanıcıYasi

//Kesirli sayılar Double-float

val pi = 3.14 --> type değeri double dır vede kesirli sayılardada eğer bir şey belirtmesseniz type değeri double olur ve ınteger daki gibi burada da kaplayacağı alan vardır ve şunlardır.


Tür               Boyut (bit)                 Önemli parçalar            Üs bitleri                Ondalık basamaklar



Float             32                          24                         8                         6-7


Double            64                          53                        11                         15-16

default halinin double olma sebebi kotlinin yazılımcıların doublen yeterli olacağını düşünmesidir hafıza meselesi açıkcası bu durum pi nin mesela 3.14 den başlayarak belli seviyede alabilir float hafızada belirli bir alan tutabilir ve daha az sayıda küsürat alabilir double da bu durum daha fazladır 

float tanımlamada şöyle  bir durum var sadece float tanımlamak için yapılması gereken bir durum vardır 

var pi : Float = 3.14f --> tanımlarken sonuna f koymalıyız kotlin daha çok double kullanmamızı ister eğer illa float tanımlaman lazımsa değerin sonuna f koymalıyız

//String Metinler

metinsel ifadeler bir çok yazılım dilindede olduğu gibi "" arasında tanımlanır değişkene tanımlamak için şu şekilde yaparız

val ad = "ErenCan"
ad değişkenini değiştirmeyeceğim için val kullandım

string ifadeyi şu şekilde tanımlamamıza gerek yoktur
val ad : String = "ErenCan" çünkü çift tırnak arasına yazılan herşeyi metinsel ifade oluyor 

string ifadelerde özellikler elbette vardır örneğin tanımlı olan bir metini komple büyük harf yapmak isterseniz uppercase metodunu kullana bilirsiniz şu şekilde

fun main(){
    val isim = "eren"
    println(isim.uppercase())//uppercase bu şekilde tanımlanır ve tüm harfleri büyük yaptı çıktımın çıktı EREN 
}

string ifadelerde toplama şu şekildedir toplama bildiğimiz toplama değil yan yana koymaktır örneğin

val ad = "eren"
val soyad = "can" 
println(ad+soyad)//çıktı erencan

integer ifade olurda string ifade olursa yine bir şey değişmez toplamada string ifade kurali aynıdır

val x = "15"
val y = "30"
prinln(x+y)// çıktı 1530 olarak verir eğer string veri çekiyorsanız ve bunlar sayıysa tür dönüşümü yapmalısınız

//Dönüşümler ve Init
initalize,init,initialization --> bu durum değişkene verinin atanma durumudur örneğin değeri atanmamış olan bir değişkenimi kullanmam için veri atayacağım zaman işte o atama esnasına init oluyo yani 

var x : String buraı değil burada x değerine veri girmedik

x = "eren" işte burası init kısmı x değerine eren ifadesini girdik

tür dönüşümü de şu şekildedir

val x = "15"
println(x.toInt()) yazarsak buşekilde x değerini integer olarak alabilirim 

örneğin bu şekilde toplama yapabilirim ama şunu unutmamalıyız içerik sayı olmalı şimdi yapacağım örnekte sonuç ifadesini de değere atayacağım 

val x = "15"
xInt = x.toInt()
println(xInt+5) çıktım 20 olacaktır bu metod mantıklı ise kullanılmalıdır x değeri on bes gibi metinsel bir ifade de olabilir bu yüzden gelen verinin içeriği sayı olusa bu şekilde değerlendirebiliriz

bu sadece stringten integer a olan bir dönüşüm değildir örneğin 

val x = 30

println(x.toLong()) // long değerine atadım artık integer değerinde değil bu şekilde bir sürü tür dönüşümü vardır örneğin toByte da vardır toString te 
