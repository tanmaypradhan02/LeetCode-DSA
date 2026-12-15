class Solution {
    public int minimumDeletions(String word, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (int i = 0; i < word.length(); i++) {
            freq[word.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        int ans = word.length();

        // Try every non-zero frequency as minimum
        for (int i = 0; i < 26; i++) {

            if (freq[i] == 0) {
                continue;
            }

            int minFreq = freq[i];
            int deletions = 0;

            for (int j = 0; j < 26; j++) {

                if (freq[j] == 0) {
                    continue;
                }

                if (freq[j] < minFreq) {
                    // Delete all occurrences
                    deletions += freq[j];
                }
                else if (freq[j] > minFreq + k) {
                    // Delete extra occurrences
                    deletions += freq[j] - (minFreq + k);
                }
            }

            ans = Math.min(ans, deletions);
        }

        return ans;
    }
}