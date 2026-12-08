class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap();
        for (int n : nums) {
            var existingValue = map.get(n);
            if (existingValue != null) {
                map.put(n, existingValue + 1);
            } else {
                map.put(n, 1);
            }
        }

        int[] arr = map.entrySet()
                        .stream()
                        .sorted(Map.Entry.comparingByValue())
                        .mapToInt(e -> e.getKey())
                        .toArray();

        return Arrays.copyOfRange(arr, arr.length - k, arr.length);
    }
}
