public class MonitorThread implements Runnable {

    public void run() {
        Util util = new Util();
        while (true) {
            if (MerkleManager.sMerkleRoot != null) {
                if (MerkleManager.sMerkleRoot == MerkleManager.userWord) {
                    System.out.println("You win: " + MerkleManager.userWord);
                } else if (MerkleManager.sMerkleRoot != MerkleManager.userWord) {
                    System.out.println("You lost: " + MerkleManager.userWord);
                    System.exit(0);
                    }
                } else if (MerkleManager.strikes == 3) {
                    System.out.println("3 strikes: you lost!");
                    System.exit(0);
                }

                util.sleep(1);
            }
        }
    }
