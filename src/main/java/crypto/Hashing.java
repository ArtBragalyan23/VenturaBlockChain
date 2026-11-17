package crypto;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.Objects;

public final class Hashing {
    private static final String ALGORITHM = "SHA-256";
    private Hashing(){}
    public static String hashString(String data) {
        Objects.requireNonNull(data, "невозможно хэшировать null");
        try {
            MessageDigest digest = MessageDigest.getInstance(ALGORITHM);
            byte[] dataBytes = data.getBytes(StandardCharsets.UTF_8);
            byte[] hashBytes = digest.digest(dataBytes);
            return HexFormat.of().formatHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("Алгоритм не найден", e);
        }
    }
}
