package org.example;

import java.util.*;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //System.out.println(medianOfTwoSortedArrays(new int[]{1,2,3,4,5}, new int[]{6,7,8,9,10}));
        System.out.println(findMedianSortedArrays(new int[]{1,2,3,4,5}, new int[]{6,7,8,9,10}));
    }

    public static int lengthOfLongestSubstring(String s) {
        if(s.isEmpty()){
            return 0;
        }
        if(s.length() == 1){
            return 1;
        }
        List<String> answerString = new ArrayList<>();
        HashMap<Integer,List<String>> map = new HashMap<>();
        int iteratingIndex = 0;
        String origStr = s;
        while(true) {
            System.out.println("s = " + s);
            for (int i = 0; i < s.length(); i++) {
                if (!answerString.contains(s.substring(i, i + 1))) {
                    answerString.add(s.substring(i, i + 1));
                } else {
                    iteratingIndex += 1;
                    map.put(answerString.size(), answerString);
                    break;
                }
            }
            if(iteratingIndex == 0){
                map.put(answerString.size(),answerString);
                break;
            } else if( iteratingIndex < s.length())  {
                s = origStr.substring(iteratingIndex);
                answerString = new ArrayList<>();
            } else {
                break;
            }
        }
        System.out.println("map contents = " + map );
        return map.entrySet().stream().mapToInt(e->e.getValue().size()).max().orElse(0);
    }

    public static int lengthOfLongestSubstringOptimized(String s) {
        int maxLength = 0;
        int windowStart = 0;
        Map<Character, Integer> lastSeenAt = new HashMap<>();

        for (int windowEnd = 0; windowEnd < s.length(); windowEnd++) {
            char c = s.charAt(windowEnd);

            if (lastSeenAt.containsKey(c) && lastSeenAt.get(c) >= windowStart) {
                windowStart = lastSeenAt.get(c) + 1;
            }

            lastSeenAt.put(c, windowEnd);
            maxLength = Math.max(maxLength, windowEnd - windowStart + 1);
        }

        return maxLength;
    }

    public static double medianOfTwoSortedArrays(int[] nums1, int[] nums2) {

        Integer[] wrapped = new Integer[nums1.length + nums2.length];

        for (int i = 0; i < nums1.length; i++) {
            wrapped[i] = Integer.valueOf(nums1[i]);
        }
        System.out.println("wrapped array = " + wrapped.length);
        for (int i = 0; i < nums2.length; i++) {
            System.out.println("i = " + i);
            wrapped[nums1.length+i] = Integer.valueOf(nums2[i]);
        }
        System.out.println("wrapped array = " + Arrays.toString(wrapped));
        List<Integer> combined = new ArrayList<>();
        combined.addAll(Arrays.asList(wrapped));
        Collections.sort(combined);
        int mid = combined.size() / 2;
        if (combined.size() % 2 == 0) {
            return (combined.get(mid - 1).floatValue() + combined.get(mid).floatValue()) / 2.0f;
        } else {
            return combined.get(mid);
        }
    }

    public static double  findMedianSortedArrays(int[] arr1, int[] arr2) {
        int[] result = new int[arr1.length + arr2.length];

        int i = 0; // Pointer for arr1
        int j = 0; // Pointer for arr2
        int k = 0; // Pointer for result array

        // 1. Compare elements from both arrays until one runs out
        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }

        // 2. If elements remain in arr1, copy them over
        while (i < arr1.length) {
            result[k++] = arr1[i++];
        }

        // 3. If elements remain in arr2, copy them over
        while (j < arr2.length) {
            result[k++] = arr2[j++];
        }
        int mid = result.length / 2;
        if (result.length % 2 == 0) {
            return (double) (result[mid - 1] + result[mid]) / 2.0f;
        } else {
            return (double) result[mid];
        }
    }
}
