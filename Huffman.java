import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.ArrayList;
import java.util.Stack;
public class Huffman {
    private class HuffmanNode {
        char c;
        int frequency;
        HuffmanNode left;
        HuffmanNode right;

        public HuffmanNode(char c, int f) {
            this.c = c;
            frequency = f;
        }

        public HuffmanNode(HuffmanNode right, HuffmanNode left) {
            this.left = left;
            this.right = right;
            frequency = right.frequency + left.frequency;
            c = '$';
        }
    }

    private HashMap<Character, Integer> fMap = new HashMap<>();
    private String inputText;
    private PriorityQueue<HuffmanNode> minHeap = new PriorityQueue<>((a,b) -> a.frequency - b.frequency);
    private Map<Character, String> codes = new HashMap<>();
    private HuffmanNode root;

    public Huffman(String text) {
        inputText = text;
        buildFrequencyMap(text);
    }

    public void printFrequencyMap() {
        for (Map.Entry<Character, Integer> entry : fMap.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public void buildFrequencyMap(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (fMap.containsKey(text.charAt(i))) {
                int count = fMap.get(text.charAt(i));
                fMap.put(text.charAt(i), count + 1);
            } else {
                fMap.put(text.charAt(i), 1);
            }
        }
    }

    public void buildMinHeap() {
        ArrayList<Character> used = new ArrayList<>();
        for (int i = 0; i < inputText.length(); i++) {
            if (used.contains(inputText.charAt(i)) == false) {
                minHeap.add(new HuffmanNode(inputText.charAt(i), fMap.get(inputText.charAt(i))));
                used.add(inputText.charAt(i));
            }
        }
    }

    public void buildHuffman() {
        while (minHeap.size() > 1) {
            HuffmanNode left = minHeap.remove();
            HuffmanNode right = minHeap.remove();
            HuffmanNode parent = new HuffmanNode(left, right);
            minHeap.add(parent);
        }
        root = minHeap.remove();
    }

    public void genCode() {
        codes.clear();
        if (root == null) {
            return;
        }
        Stack<HuffmanNode> nodes = new Stack<>();
        Stack<String> paths = new Stack<>();
        nodes.push(root);
        paths.push("");
        while (!nodes.isEmpty()) {
            HuffmanNode ph = nodes.pop();
            String curPath = paths.pop();
            if (ph.left == null && ph.right == null) {
                codes.put(ph.c, curPath);
            } else {
                if (ph.right != null) {
                    nodes.push(ph);
                    paths.push(curPath + "0");
                }
                if (ph.left != null) {
                    nodes.push(ph.left);
                    paths.push(curPath + "0");
                }
            }
        }
    }

    public String encode(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            result += codes.get(text.charAt(i));
        }
        return result;
    }

    public void printStatus() {
        System.out.println("\nFrequency Table:");
        ArrayList<Character> fKeys = new ArrayList<>(fMap.keySet());
        for (int i = 0; i < fKeys.size(); i++) {
            char key = fKeys.get(i);
            int val = fMap.get(key);
            System.out.println(key + ": " + val);
        }
        System.out.println("\nHuffman Codes: ");
        ArrayList<Character> codeKeys = new ArrayList<>(codes.keySet());
        for(int i = 0; i < codeKeys.size(); i++){
            char key = codeKeys.get(i);
            String val = codes.get(key);
            System.out.print(key + ": " + val);
        }
    }
    }

