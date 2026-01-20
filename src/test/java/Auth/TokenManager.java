package Auth;

import Config.ConfigReader;

import java.util.Base64;

public class TokenManager {

    private static String token;
    private static long expiryTime = 0;

    public static synchronized String getToken() {

        // If token exists AND not expired → reuse
        if (token != null && System.currentTimeMillis() < expiryTime) {
            return token;
        }

        // Else → reload token
        token = ConfigReader.get("staticToken");

        expiryTime = extractExpiry(token);

        return token;
    }

    // Decode JWT and extract expiry
    private static long extractExpiry(String jwt) {

        String[] parts = jwt.split("\\.");
        String payload = new String(
                Base64.getUrlDecoder().decode(parts[1])
        );

        // payload contains "exp": <unix time>
        long exp = Long.parseLong(
                payload.split("\"exp\":")[1].split(",")[0]
        );

        return exp * 1000; // convert to millis
    }
}
