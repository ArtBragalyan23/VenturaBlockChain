package chain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class BlockChain {
    private final List<Block> chain = new ArrayList<>();
    private final int difficulty;

    public BlockChain(int difficulty) {
        this.difficulty = difficulty;
        chain.add(createGenesisBlock());
    }

    private Block createGenesisBlock() {
        Block genesisBlock = new Block(0, 22, "VenturaBlock", "0", 0);
        return genesisBlock;
    }

    public Block getLatestBlock() {
        Block latestBlock = chain.getLast();
        return latestBlock;
    }

    public void addBlock(String data) {
        int index = getLatestBlock().getIndex() + 1;
        long createdAt = Instant.now().toEpochMilli();
        String previousHash = getLatestBlock().getHash();
        long nonce = 0;
        Block block = new Block(index, createdAt, data, previousHash, nonce);
        chain.add(block);
    }

    public boolean isValid() {
        for (int i = 1; i < chain.size(); i++) {
            Block current = chain.get(i);
            Block previous = chain.get(i - 1);
            if (!current.getHash().equals(current.calculateHash())) {
                return false;
            }
            if (!current.getPreviousHash().equals(previous.getHash())) {
                return false;
            }
        }
        return true;
    }
}
