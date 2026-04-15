import java.util.Random;
public class EncodingSystem {
    public static void main(String[] args){
        String [] texts = {"marcus fenix is a gear", "one good star trek movie", "phantom menace sucks"};
        String [] result = new String[texts.length];
        for(int i = 0; i < texts.length; i++){
            String cur = texts[i];
            Huffman huffman = new Huffman(cur);
            huffman.buildMinHeap();
            huffman.buildHuffman();
            huffman.genCode();
            result[i] = huffman.encode(cur);
            huffman.printStatus();
        }
        System.out.println("All Encoded Strings: ");
        for(int i = 0; i < result.length; i++){
            System.out.println(result[i]);
        }
        String highestCode = "";
        for(int i = 0; i < result.length; i++){
           if(result[i].length() > highestCode.length()){
               highestCode = result[i];
           }
        }
        System.out.println("\nHighest Code retrieved: " + highestCode);
        for(int i = 0; i < result.length; i++){
            int ranDex = (int) (Math.random() * result.length);
            String ph = result[i];
            result[i] = result[ranDex];
            result[ranDex] = ph;
        }
        System.out.println("Shuffled Encoded Strings: ");
        for(int i = 0; i < result.length; i++){
            System.out.println(result[i]);
        }
    }

}
