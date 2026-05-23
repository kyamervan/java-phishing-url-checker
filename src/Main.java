public static void main(String[] args) {

    String[] testUrls = {
            "https://www.github.com",

            "http://www.kendi-blog-sitem.com",

            "https://amazon.com.odeme-guncelle.com/update/account",

            "https://www.google.com@hacker-sitesi.net/login",

            "http://192.168.1.55/secure/verify",

            "http://paypal.com@10.0.0.1/login/update/account",

            "merhaba-ben-url-degilim-siradan-bir-yaziyim"
    };

    for (int i = 1; i < testUrls.length; i++) {
        System.out.println("Test " + (i + 1) + ": " + testUrls[i]);
        System.out.println(PhishingURLChecker.analyzeUrl(testUrls[i]));
        System.out.println("--------------------------------------------------");
    }
}