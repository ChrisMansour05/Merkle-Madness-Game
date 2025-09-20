import java.util.ArrayList;

public class MerkleThread implements Runnable {

    public static volatile ArrayList<String> lstWords;

    private int iMerkleTreeInputs = 4;

    public void run() {
        Util util = new Util();
        lstWords = new ArrayList<>();

        while (true) {
            util.sleepRandomTime("MerkleThread");
            String sNewWord = MerkleManager.grabWord();
            if (sNewWord != null) {
                System.out.println("Merkle grabbed word: "  + sNewWord);
                lstWords.add(sNewWord);
                if (lstWords.size() == iMerkleTreeInputs) {
                    MerkleManager.sMerkleRoot = util.getMerkleRoot(lstWords);
                }
            }
        }
    }

}