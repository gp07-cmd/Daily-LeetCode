record Pair(Character c, Integer i) {
}

class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            Character c = s.charAt(i);
            mp.put(c, mp.getOrDefault(c, 0) + 1);
        }

        List<Pair> ls = new ArrayList<>();
        for (Character c : mp.keySet()) {
            ls.add(new Pair(c, mp.get(c)));
        }
        ls.sort((a, b) -> a.i() - b.i());
        int numberOfUniqueCharacter = ls.size();
        int requiredDeletion = numberOfUniqueCharacter - k;
        for (int i = 0; i < requiredDeletion; i++) {
            ls.removeFirst();
        }
        int remainingChars = 0;
        for (var l : ls) {
            remainingChars += l.i();
        }
        return s.length() - remainingChars;
    }
}