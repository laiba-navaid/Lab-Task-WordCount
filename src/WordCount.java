class WordCount {
    private String[] words;   // stores words
    private int[] counts;     // stores how many times
    private int size;         // how many unique words

    // Constructor: runs when object is made
    public WordCount(String input) {
        words = new String[input.split(" ").length];
        counts = new int[input.split(" ").length];
        size = 0;
        processInput(input); // split and count
    }

    // Break sentence into words
    private void processInput(String input) {
        String[] allWords = input.split("\\s+"); // cut by spaces
        for (String word : allWords) {
            addWord(word); // check each word
        }
    }

    // Add word into arrays
    private void addWord(String word) {
        for (int i = 0; i < size; i++) {
            if (words[i].equals(word)) { // found same word
                counts[i]++;             // increase count
                return;
            }
        }
        // if new word
        words[size] = word;
        counts[size] = 1;
        size++;
    }

    // Show result
    public void displayCounts() {
        System.out.println("Word Frequencies:");
        for (int i = 0; i < size; i++) {
            System.out.println(words[i] + " : " + counts[i]);
        }
    }
}


