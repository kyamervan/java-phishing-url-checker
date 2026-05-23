# Phishing URL Checker 🎣

🌍 **[English](#english) | 🇹🇷 [Türkçe](#türkçe)**

---

<h2 id="english">🇬🇧 English</h2>

A lightweight, heuristic-based URL analysis tool written in pure Java. This tool evaluates URLs for common phishing characteristics and returns a risk score along with a detailed JSON report.

### 🚀 Features
* **Domain Spoofing Detection:** Identifies attempts to mimic popular brands (e.g., `paypal.com.evil.com`).
* **Protocol Analysis:** Flags unencrypted `http://` connections.
* **IP-Based URL Detection:** Detects when IP addresses are used instead of standard domain names to bypass filters.
* **Obfuscation Checks:** Catches URL redirection vulnerabilities like the `@` symbol.
* **Suspicious Keyword Matching:** Scans for keywords commonly used in social engineering attacks (e.g., *login, verify, secure*).

### 🛠️ Usage
This project uses core Java with zero external dependencies (no Maven/Gradle required). Just compile and run!

```bash
javac PhishingUrlChecker.java
java PhishingUrlChecker
```

### 🧠 Motivation
This project was developed to understand the anatomy of phishing attacks and practice heuristic analysis techniques. The core logic was built with AI assistance, and I refactored the architecture to its current modular state to demonstrate my understanding of OOP and basic security concepts.

---

<h2 id="türkçe">🇹🇷 Türkçe</h2>

Sadece çekirdek Java kullanılarak yazılmış, sezgisel (heuristic) tabanlı hafif bir URL analiz aracı. URL'leri yaygın oltalama taktiklerine karşı inceler, risk skoru hesaplar ve JSON formatında detaylı bir rapor sunar.

### 🚀 Özellikler
* **Alan Adı Taklidi (Spoofing) Tespiti:** Popüler markaları alt alan adı (subdomain) gibi göstererek yapılan taklitleri yakalar (Örn: `paypal.com.evil.com`).
* **Protokol Analizi:** Şifrelenmemiş güvensiz `http://` bağlantılarını tespit eder.
* **IP Tabanlı URL Tespiti:** Filtreleri atlatmak için alan adı yerine doğrudan IP adresi kullanımını yakalar.
* **Gizleme (Obfuscation) Kontrolü:** URL içinde yönlendirme zafiyeti yaratan `@` işareti gibi sembolleri bulur.
* **Şüpheli Kelime Taraması:** Sosyal mühendislik saldırılarında sıkça kullanılan kelimeleri (örn: *login, verify, fatura*) tespit eder.

### 🛠️ Kullanım
Bu proje dış kütüphane (Maven/Gradle vb.) gerektirmez. Sadece derleyip çalıştırabilirsiniz.

```bash
javac PhishingUrlChecker.java
java PhishingUrlChecker
```

### 🧠 Motivasyon
Bu proje, oltalama (phishing) saldırılarının anatomisini anlamak ve sezgisel analiz yeteneklerimi geliştirmek amacıyla yazılmıştır. Temel kurgu yapay zeka araçlarından destek alınarak oluşturulmuş; ardından Nesne Yönelimli Programlama (OOP) ve temel siber güvenlik prensiplerine uygun olarak tarafımca baştan yazılıp (refactor edilip) bu modüler hale getirilmiştir.

---

## 📄 Example Output / Örnek Çıktı
```json
{
  "url": "[http://paypal.com@10.0.0.1/login](http://paypal.com@10.0.0.1/login)",
  "risk": "HIGH",
  "score": 8,
  "reasons": [
    "HTTPS yerine HTTP kullanılmış.",
    "Domain yerine doğrudan IP adresi yazılmış.",
    "URL içinde yönlendirme zafiyeti (@) var.",
    "Şüpheli kelime tespit edildi: login"
  ]
}
```