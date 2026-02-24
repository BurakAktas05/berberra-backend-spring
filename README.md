# 💈 Berberra - Barbershop Appointment API

Berberra, modern berber salonları için geliştirilmiş, güvenli ve ölçeklenebilir bir randevu yönetim sistemi backend projesidir. SOLID prensipleri, temiz kod (Clean Code) ve sektör standartları gözetilerek **Spring Boot** kullanılarak tasarlanmıştır.

## 🚀 Teknolojiler ve Araçlar
* **Backend:** Java 17, Spring Boot 3
* **Veritabanı:** PostgreSQL, Spring Data JPA
* **Veri Dönüşümü (Mapping):** MapStruct (Derleme zamanı güvenliği için)
* **Boilerplate Yönetimi:** Lombok
* **Mimari:** RESTful API, N-Tier Architecture (Controller, Service, Repository)

## 🛡️ Öne Çıkan Mühendislik Pratikleri

* **İş Kuralları (Business Logic):** * Aynı saat dilimine veya dolu saatlere çifte randevu (Double-booking) alınması engellenmiştir.
    * Müşterilerin aynı anda birden fazla aktif randevu alması kısıtlanmıştır.
* **Soft Delete:** Randevular veritabanından tamamen silinmez (Hard Delete). Bunun yerine statüleri `CANCELLED` olarak güncellenir. Bu sayede veri bütünlüğü ve analitik raporlama yeteneği korunur.
* **IDOR Koruması (Güvenlik):** İptal işlemlerinde URL'deki ID ile yetinilmez, HTTP Header (`X-Customer-Id`) üzerinden sahiplik doğrulaması yapılarak yetkisiz işlemler engellenir.
* **Global Exception Handling:** İş mantığı hataları, frontend'in kolayca işleyebileceği standart JSON formatlarında (örn: `400 Bad Request`) dönülür.
* **Çevresel Değişkenler (Env Variables):** Hassas veritabanı şifreleri kod içine (hardcoded) yazılmamış, sistem değişkenlerine bağlanmıştır.

## 📌 Temel API Uçları (Endpoints)

| HTTP Metodu | Uç Nokta (Endpoint) | Açıklama |
| :--- | :--- | :--- |
| `GET` | `/api/v1/customers/phone/{phone}` | Telefon numarası ile müşteri girişi/sorgulaması |
| `GET` | `/api/v1/barbers` | Sistemdeki tüm berberleri listeler |
| `GET` | `/api/v1/appointments/barber/{id}/booked-hours` | Seçilen berberin dolu randevu saatlerini döner |
| `POST` | `/api/v1/appointments` | Yeni randevu oluşturur (Çakışma kontrollü) |
| `PATCH` | `/api/v1/appointments/{id}/cancel` | Randevuyu iptal eder (IDOR korumalı, Soft Delete) |
| `GET` | `/api/v1/appointments/customer/{id}` | Müşterinin kendi randevu geçmişini/geleceğini listeler |
| `GET` | `/api/v1/appointments/barber/{id}/details` | Berberin kendi takvimini müşteri detaylarıyla listeler |

## ⚙️ Kurulum ve Çalıştırma

Projeyi kendi bilgisayarınızda çalıştırmak için aşağıdaki adımları izleyin:

1. PostgreSQL üzerinde `berberra_db` adında boş bir veritabanı oluşturun.
2. IDE'niz üzerinden aşağıdaki ortam değişkenlerini (Environment Variables) tanımlayın:
    * `DB_NAME`: berberra_db
    * `DB_USER`: [postgresql_kullanici_adiniz]
    * `DB_PASS`: [postgresql_sifreniz]
3. Maven kullanarak projeyi derleyin (MapStruct Impl sınıflarının oluşması için gereklidir):
   ```bash
   mvn clean install