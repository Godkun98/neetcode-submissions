


class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        // Part 1: Count frequencies
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Part 2: Create buckets
        ArrayList<Integer>[] buckets = new ArrayList[nums.length + 1];

        for (int i = 0; i <= nums.length; i++) {
            buckets[i] = new ArrayList<>();
        }

        // Part 3: Distribute numbers into buckets
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int number = entry.getKey();
            int frequency = entry.getValue();

            buckets[frequency].add(number);
        }

        // Part 4: Extract top K elements
        int[] result = new int[k];
        int index = 0;

        for (int i = nums.length; i >= 1; i--) {

            for (int num : buckets[i]) {

                result[index++] = num;

                if (index == k) {
                    return result;
                }
            }
        }

        return result;
    }
}
