// Time Complexity = O(n + m)
// Space Complexity = O(1) because the set stores at most 26 values.

public static String twoStrings(String s1, String s2) {
    // Write your code here
        Set<Character> set1 = new HashSet<>();
        for(char c: s1.toCharArray()){
            set1.add(c);
        }
        
        for (char c : s2.toCharArray()){
            if (set1.contains(c)){
                return "YES";
            }
        }
        return "NO";

    }
