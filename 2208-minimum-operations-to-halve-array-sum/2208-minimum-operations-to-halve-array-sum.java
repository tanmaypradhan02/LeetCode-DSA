class Solution {
    public int halveArray(int[] nums) {
        PriorityQueue<Double> pq = new PriorityQueue<>(Collections.reverseOrder());

        double sum = 0;

        // Calculate sum and add elements to max heap
        for (int num : nums) {
            sum += num;
            pq.add((double) num);
        }

        double target = sum / 2.0;
        double reduced = 0;

        int operations = 0;

        while (reduced < target) {

            double largest = pq.poll();

            double half = largest / 2.0;

            reduced += half;

            pq.add(half);

            operations++;
        }

        return operations;
    }
}