package transactions;

import crypto.Hashing;

import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Objects;

public class Transaction {
    private final String sender;
    private final String recipient;
    private final long amount;
    private final long nonce;
    private final PublicKey senderPublicKey;
    private String signature;

    public Transaction(String sender, String recipient, long amount, long nonce, PublicKey senderPublicKey) {
        Objects.requireNonNull(sender, "Значение отправитель не может быть null");
        this.sender = sender;
        Objects.requireNonNull(recipient, "Значение получателя не может быть null");
        this.recipient = recipient;
        this.amount = amount;
        this.nonce = nonce;
        Objects.requireNonNull(senderPublicKey, "Значение публичного ключа не может быть null");
        this.senderPublicKey = senderPublicKey;
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма не может равняться 0 или меньше 0");
        }

    }

    public String calculateHash() {
        StringBuilder sb = new StringBuilder();
        sb.append(sender)
                .append(" | ")
                .append(recipient)
                .append(" | ")
                .append(amount)
                .append(" | ")
                .append(nonce);
        return Hashing.hashString(sb.toString());
    }
    public void sign(PrivateKey privateKey){
    }
}



