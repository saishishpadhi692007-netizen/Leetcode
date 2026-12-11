class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // earliestPrefix[i] = smallest index in t needed to match s[0..i-1], or m if impossible
        int[] earliestPrefix = new int[n + 1];
        earliestPrefix[0] = -1;
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                earliestPrefix[i + 1] = tPtr;
                tPtr++;
            } else {
                // Fill remaining entries with m to mark unreachable prefixes
                for (int k = i; k < n; k++) {
                    earliestPrefix[k + 1] = m;
                }
                break;
            }
        }

        // If all characters of s matched in order, 0 replacements already work
        if (earliestPrefix[n] < m) {
            return true;
        }

        // latestSuffix[i] = largest index in t where s[i..n-1] can start matching, or -1 if impossible
        int[] latestSuffix = new int[n + 1];
        latestSuffix[n] = m;
        int tRevPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tRevPtr >= 0 && t.charAt(tRevPtr) != s.charAt(i)) {
                tRevPtr--;
            }
            if (tRevPtr >= 0) {
                latestSuffix[i] = tRevPtr;
                tRevPtr--;
            } else {
                for (int k = i; k >= 0; k--) {
                    latestSuffix[k] = -1;
                }
                break;
            }
        }

        // Try replacing s[i] for each index i
        for (int i = 0; i < n; i++) {
            int leftEnd = earliestPrefix[i];
            int rightStart = latestSuffix[i + 1];

            // Must have a valid prefix before i, a valid suffix after i,
            // and at least one index in t strictly between leftEnd and rightStart
            if (leftEnd < m && rightStart >= 0 && rightStart - leftEnd >= 2) {
                return true;
            }
        }

        return false;
    }
}