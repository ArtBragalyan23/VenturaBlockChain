package chain;
import crypto.Hashing;
public final class Block {
    private final int index;
    private final long createdAt;
    private final String data;
    private final String previousHash;
    private final long nonce;
    private final String hash;

    public Block(int index, long createdAt, String data, String previousHash, long nonce) {
        this.index = index;
        this.createdAt = createdAt;
        this.data = data;
        this.previousHash = previousHash;
        this.nonce = nonce;
        this.hash = calculateHash();
    }

    public String calculateHash() {
        StringBuilder sb = new StringBuilder();
        sb.append(index)
                .append(" | ")
                .append(createdAt)
                .append(" | ")
                .append(data)
                .append(" | ")
                .append(previousHash)
                .append(" | ")
                .append(nonce);
        return Hashing.hashString(sb.toString());

    }

    public int getIndex() {
        return index;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public String getData() {
        return data;
    }

    public String getPreviousHash() {
        return previousHash;
    }

    public long getNonce() {
        return nonce;
    }

    public String getHash() {
        return hash;
    }
}

