class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        char[] str = new char[n];
        boolean[] visited = new boolean[n];

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (List<Integer> pair : pairs) {
            map.computeIfAbsent(pair.get(0), k -> new ArrayList<>()).add(pair.get(1));
            map.computeIfAbsent(pair.get(1), k -> new ArrayList<>()).add(pair.get(0));
        }
        
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                Queue<Integer> queue = new LinkedList<>();
                queue.offer(i);
                visited[i] = true;
                List<Integer> pos = new ArrayList<>();
                List<Character> chrs = new ArrayList<>();
                while (!queue.isEmpty()) {
                    int curr = queue.poll();
                    pos.add(curr);
                    chrs.add(s.charAt(curr));
                    for (int num : map.getOrDefault(curr, new ArrayList<>())) {
                        if (!visited[num]) {
                            queue.offer(num);
                            visited[num] = true;
                        }
                    }
                }

                Collections.sort(pos);
                Collections.sort(chrs);

                for (int j = 0; j < pos.size(); j++) {
                    str[pos.get(j)] = chrs.get(j);
                }
            }
        }

        return new String(str);

    }
}