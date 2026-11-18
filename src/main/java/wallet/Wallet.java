package wallet;

import crypto.Hashing;
import crypto.Keys;

import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;

public class Wallet {
    private final PrivateKey privateKey;
    private final PublicKey publicKey;
    private final String address;

    public Wallet() {
        KeyPair keyPair = Keys.generateKeyPair();
        this.privateKey = keyPair.getPrivate();
        this.publicKey = keyPair.getPublic();
        byte[] keyByte = publicKey.getEncoded();
        String keyString = Base64.getEncoder().encodeToString(keyByte);
        this.address = Hashing.hashString(keyString);
    }

    public PublicKey getPublicKey() {
        return publicKey;
    }

    public String getAddress() {
        return address;
   }

}
