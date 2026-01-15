# SmartLibraryPlus – Final Ödevi

## Proje Açıklaması
Bu proje, final ödevi kapsamında geliştirilmiş konsol tabanlı bir kütüphane sistemidir.  
Amaç; nesneye yönelik programlama (OOP) mantığını, entity ilişkilerini ve Hibernate ORM kullanımını uygulamalı olarak gösterebilmektir.

Veritabanı olarak SQLite kullanılmıştır ve tablolar Hibernate tarafından otomatik olarak oluşturulmaktadır.

---

## Kullanılan Teknolojiler
- Java  
- Hibernate ORM  
- SQLite  
- Maven  
- Annotation tabanlı mapping (@Entity, @OneToMany, @ManyToOne, @OneToOne)

---

## Proje Yapısı
- entity → Book, Student, Loan sınıfları  
- dao → CRUD işlemlerinin yapıldığı sınıflar  
- util → Hibernate bağlantı ayarları  
- app → Konsol menüsünün bulunduğu Main sınıfı  

---

## Entity İlişkileri
- Student – Loan → OneToMany / ManyToOne  
- Loan – Book → OneToOne  

Book sınıfında kitap durumu tutulmaktadır:
- AVAILABLE (Müsait)
- BORROWED (Ödünçte)

---

## Uygulama Menüsü
Uygulama çalıştırıldığında kullanıcıya aşağıdaki menü sunulmaktadır:

1 - Kitap Ekle  
2 - Kitapları Listele  
3 - Öğrenci Ekle  
4 - Öğrencileri Listele  
5 - Kitap Ödünç Ver  
6 - Ödünç Listesini Görüntüle  
7 - Kitap Geri Teslim Al  
8 - Kitap Sil  
9 - Öğrenci Sil  
0 - Çıkış  

---

## Notlar
- Ödünç verilen kitap tekrar ödünç verilemez.  
- Kitap iade edildiğinde returnDate güncellenir ve kitap tekrar AVAILABLE olur.  
- JDBC ile doğrudan SQL kullanılmamıştır, tüm işlemler Hibernate üzerinden yapılmaktadır.
