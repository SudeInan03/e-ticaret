# 🛍️ Spring Boot E-Ticaret Backend Projesi

Bu proje, bir e-ticaret sisteminin temel gereksinimlerini karşılamak amacıyla **Katmanlı Mimari (Layered Architecture)** prensiplerine uygun olarak geliştirilmiş bir RESTful API backend uygulamasıdır.

## 🚀 Kullanılan Teknolojiler
* **Backend:** Java 17 / Spring Boot 3.x
* **Veri Tabanı:** H2 Database (In-Memory)
* **Dokümantasyon & Test:** Swagger UI (OpenAPI 3.0)
* **Veri Erişimi:** Spring Data JPA / Hibernate

## 🏗️ Proje Mimari Yapısı
Proje, kurumsal standartlara uygun olarak 4 temel katmandan oluşmaktadır:
1. **Controller:** Dış dünyadan gelen HTTP isteklerini karşılayan kapı.
2. **Service:** İş mantığının (Business Logic) işletildiği merkez üssü.
3. **Repository:** Veri tabanı sorgularını (JPA) yöneten katman.
4. **Model/Entity:** Veri tabanındaki tabloların şablonları.

## 🛠️ Kurulum ve Çalıştırma
1. Projeyi bilgisayarınıza klonlayın veya indirin.
2. IntelliJ IDEA veya herhangi bir Java IDE'si ile projeyi açın.
3. Maven bağımlılıklarının yüklenmesini bekleyin.
4. `EcomerceApplication.java` dosyasını çalıştırın.

## 🔗 Önemli Bağlantılar (Uygulama Çalışırken)
* **Swagger API Test Arayüzü:** [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
* **Müşteri Web Arayüzü:** [http://localhost:8080](http://localhost:8080)
* **H2 Veri Tabanı Paneli:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)

## Proje Raporu
https://1drv.ms/w/c/8144df8985bfc82a/IQDLLjCFRxFNT5sIaFDgkYeTAVSWo2ajkvwcFDmDzn-L8s4?e=aHAIJj


```mermaid
graph TD
    subgraph KULLANICI_ARAYUZU [Frontend / Client]
        A[index.html / Sepet & Kategoriler]
    end

    subgraph SPRING_BOOT_BACKEND [Spring Boot API Backend]
        B[ProductController <br/> HTTP İsteklerini Karşılar]
        C[ProductService <br/> İş Mantığı & Kontroller]
        D[ProductRepository <br/> Veri Erişim Katmanı / JPA]
    end

    subgraph VERI_TABANI [Data Storage]
        E[(H2 In-Memory Database)]
    end

    A -->|1. HTTP POST/GET/DELETE Requests| B
    B -->|2. Veriyi Aktarır| C
    C -->|3. Sorguyu Çalıştırır| D
    D -->|4. SQL / Kayıt İşlemi| E
    E -->|5. Tablo Verisi| D
    D -->|6. Entity / Model Nesnesi| C
    C -->|7. DTO / Liste Sonucu| B
    B -->|8. JSON Response| A

    style KULLANICI_ARAYUZU fill:#3498db,stroke:#2980b9,stroke-width:2px,color:#fff
    style SPRING_BOOT_BACKEND fill:#2ecc71,stroke:#27ae60,stroke-width:2px,color:#fff
    style VERI_TABANI fill:#e67e22,stroke:#d35400,stroke-width:2px,color:#fff
