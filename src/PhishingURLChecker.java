import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class PhishingURLChecker {

    private static final String[] SUSPICIOUS_W0RDS = {"login", "verify", "update", "secure", "account", "banking"};
    private static final String[] TARGET_BRANDS = {"paypal", "google", "apple", "microsoft", "amazon", "netflix",
    "trendyol", "amazon", "ziraat"};

    // Domain yerine doğrudan IP adresi girilip girilmediğini anlamak için Regex (Düzenli İfade) kuralı
    private static final Pattern IP_PATTERN = Pattern.compile(
            "\\b(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\b"
    );

    private static String generateJson(String url, String risk, int score, List<String> reasons) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("  \"url\": \"").append(url).append("\" ,\n");
        json.append("  \"risk\": \"").append(risk).append("\",\n");
        json.append("  \" score\": ").append(score).append(",\n");
        json.append("  \"reasons\": [\n");

        for (int i = 0; i < reasons.size(); i++) {
            json.append("    \"").append(reasons.get(i)).append("\"");
            if (i < reasons.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("  ]\n");
        json.append("}");
        return json.toString();
    }

    public static String analyzeUrl(String urlString) {
        int riskScore = 0;
        List<String> reasons = new ArrayList<>();

        try {
            URI uri = new URI(urlString);
            String domain = uri.getHost();
            String scheme = uri.getScheme();

            if (domain == null) {
                return generateJson(urlString, "ERROR", 0, List.of("Geçersiz URL Formatı."));
            }
            if (scheme != null && scheme.equalsIgnoreCase("http")) {
                riskScore += 2;
                reasons.add("HTTPS yerine HTTP kullanılmış.");
            }

            String lowerDomain = domain.toLowerCase();
            for (String brand : TARGET_BRANDS) {
                if (lowerDomain.contains(brand)) {

                    if (!lowerDomain.equals(brand + ".com") && !lowerDomain.endsWith("." + brand + ".com")) {
                        riskScore += 4;
                        reasons.add("Domain spoofing: '" + brand + "' markası taklit ediliyor");
                    }
                }
            }

            if (urlString.contains("@")) {
                riskScore += 3;
                reasons.add("URL içinde yönlendirme var.");
            }

            if (IP_PATTERN.matcher(domain).find()) {
                riskScore += 3;
                reasons.add("Domain yerine doğrudan IP adresi yazılmış.");
            }

            String riskLevel;
            if (riskScore == 0) riskLevel = "LOW";
            else if (riskScore < 4) riskLevel = "MEDIUM";
            else riskLevel = "HIGH";

            return generateJson(urlString, riskLevel, riskScore, reasons);

        } catch (URISyntaxException e) {
            return generateJson(urlString, "ERROR", 0, List.of("URL teknik olarak ayrıştırılamadı."));
        }
    }
    public static void main(String[] args) {
        String test1 = "https://www.google.com";
        String test2 = "http://paypal.com.guvenli-giris.com/login";
        String test3 = "http://192.168.1.1/update";

        System.out.println(analyzeUrl(test1));
        System.out.println(analyzeUrl(test2));
        System.out.println(analyzeUrl(test3));

    }

}
