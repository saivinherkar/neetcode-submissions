


class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if (s1.length() > s2.length()) {
            return false;
        }

        Map<Character, Integer> count1 = new HashMap<>();
        Map<Character, Integer> count2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char a = s1.charAt(i);
            char b = s2.charAt(i);

            count1.put(a, count1.getOrDefault(a, 0) + 1);
            count2.put(b, count2.getOrDefault(b, 0) + 1);
        }

        if (count1.equals(count2)) {
            return true;
        }

        for (int i = s1.length(); i < s2.length(); i++) {

            char add = s2.charAt(i);
            char remove = s2.charAt(i - s1.length());

            count2.put(add, count2.getOrDefault(add, 0) + 1);

            count2.put(remove, count2.get(remove) - 1);

            if (count2.get(remove) == 0) {
                count2.remove(remove);
            }

            if (count1.equals(count2)) {
                return true;
            }
        }

        return false;
    }
}
