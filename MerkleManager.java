public class MerkleManager {
    public static volatile String userWord;
    public static String expectedMerkleRoot;
    public static String sMerkleRoot = null;
    public static int strikes = 0;

    public void manage() {
        Util util = new Util();
        expectedMerkleRoot = util.promptUser("Enter expected Merkle Root: ");

    Thread t1 = new Thread(new MerkleThread());
    Thread t2 = new Thread(new RogueThread());
    Thread t3 = new Thread(new MonitorThread());
    t1.start();
    t2.start();
    t3.start();

        while (true) {
            String w = userWord;
            w = util.promptUser("Enter user word: ");
            System.out.println("User's entry: " + w);
            userWord = w;


        }
    }

    public static synchronized String grabWord() {
        if (userWord == null) return null;
        String w = userWord;
        userWord = null;
        return w;
    }

}
