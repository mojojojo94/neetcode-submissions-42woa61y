class Solution {
    
    private static final Map<Character, String> KEYPAD = new HashMap<>();

    static {
        KEYPAD.put('2', "abc");
        KEYPAD.put('3', "def");
        KEYPAD.put('4', "ghi");
        KEYPAD.put('5', "jkl");
        KEYPAD.put('6', "mno");
        KEYPAD.put('7', "pqrs");
        KEYPAD.put('8', "tuv");
        KEYPAD.put('9', "wxyz");
    }

    public List<String> letterCombinations(String digits) {
        List<String> result = new ArrayList<>();
        if (digits.isEmpty()) {
            return result;
        }

        backtrack(digits, 0, new StringBuilder(), result);
        return result;
    }

    private void backtrack(String digits, int index,
                           StringBuilder path, List<String> result) {
        if (index == digits.length()) {
            result.add(path.toString());
            return;
        }

        char digit = digits.charAt(index);
        String letters = KEYPAD.get(digit);

        for (int i = 0; i < letters.length(); i++) {
            path.append(letters.charAt(i));          // Choose
            backtrack(digits, index + 1, path, result);
            path.deleteCharAt(path.length() - 1);   // Undo
        }
    }
}
