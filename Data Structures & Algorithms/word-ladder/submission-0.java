class Solution {

    private class Pair {
        String word;
        int steps;

        Pair(String word, int steps) {
            this.word = word;
            this.steps = steps;
        }
    }

    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        // Step 1: Create HashSet
        Set<String> set = new HashSet<>(wordList);

        if (!set.contains(endWord)) {
            return 0;
        }

        // Step 2: Create Queue
        Queue<Pair> queue = new LinkedList<>();

        queue.offer(new Pair(beginWord, 1));
        set.remove(beginWord);

        // Step 3: BFS
        while (!queue.isEmpty()) {

            Pair curr = queue.poll();

            String word = curr.word;
            int steps = curr.steps;

            // Step 4: Check destination
            if (word.equals(endWord)) {
                return steps;
            }

            // Step 5: Convert String to character array
            char[] ch = word.toCharArray();

            for (int i = 0; i < ch.length; i++) {

                char original = ch[i];

                // Try every alphabet
                for (char c = 'a'; c <= 'z'; c++) {

                    if (c == original) {
                        continue;
                    }

                    ch[i] = c;

                    String newword = new String(ch);

                    if (set.contains(newword)) {

                        set.remove(newword);

                        queue.offer(new Pair(newword, steps + 1));
                    }
                }

                // Restore original character
                ch[i] = original;
            }
        }

        return 0;
    }
}
