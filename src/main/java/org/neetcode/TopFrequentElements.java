package org.neetcode;

import java.util.*;

public class TopFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        if (nums.length == 0) {
            throw new IllegalArgumentException("input array is empty..");
        }

        if (k > nums.length) {
            throw new IllegalArgumentException("Invalid k - k is greater than the input list");
        }

        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = heapify(k, freqMap);

        int[] frequentElements = new int[k];
        int i = 0;
        while (!minHeap.isEmpty()) {
            frequentElements[i] = minHeap.poll().getKey();
            i++;
        }

        return frequentElements;
    }

    private static PriorityQueue<Map.Entry<Integer, Integer>> heapify(int k, Map<Integer, Integer> freqMap) {
        PriorityQueue<Map.Entry<Integer, Integer>> minHeap = new PriorityQueue<>(Comparator.comparingInt(Map.Entry::getValue));

        freqMap.entrySet().forEach(entry -> {
            if (minHeap.size() >= k)  {
                if (!minHeap.isEmpty() && minHeap.peek().getValue() < entry.getValue()) {
                    minHeap.poll();
                    minHeap.offer(entry);
                }
            } else {
                minHeap.offer(entry);
            }
        });

        return minHeap;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(topKFrequent(new int[]{1, 2, 2, 3, 3, 3}, 2)));
        System.out.println(Arrays.toString(topKFrequent(new int[]{7, 7}, 1)));
    }
}
