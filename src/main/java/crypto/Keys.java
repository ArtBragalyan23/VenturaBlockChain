package crypto;

import java.security.*;

public final class Keys {
    private static final String ALGORITHM = "RSA";
    private Keys(){}
    public static KeyPair generateKeyPair(){
        try {
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance(ALGORITHM);
            keyGen.initialize(2048);
            KeyPair keyPair = keyGen.generateKeyPair();
            return keyPair;
        } catch (NoSuchAlgorithmException e){
            throw new IllegalStateException("Алгоритм не найден", e);
        }
    }
}
