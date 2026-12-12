# Maximum Product of Three Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

Find three numbers whose product is  **maximum**  and return the  **maximum**  product.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [1,2,-3]

 **Output:**  -6

 **Explanation:** 

The only three numbers are 1, 2, and -3, so the maximum product is `1  *2*  -3 = -6`.

 **Example 2:** 

 **Input:**  nums = [1,2,3,4]

 **Output:**  24

 **Explanation:** 

The largest product comes from the three greatest numbers: `2  *3*  4 = 24`.

 **Example 3:** 

 **Input:**  nums = [-1,-2,-3]

 **Output:**  -6

 **Explanation:** 

The only three numbers are -1, -2, and -3, so the maximum product is `(-1)  *(-2)*  (-3) = -6`.

 

 **Constraints:** 

- 3 <= nums.length <= 104
- -1000 <= nums[i] <= 1000

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 89.71%)  
**Memory:** 46.6 MB (beats 92.11%)  
**Submitted:** 2026-12-12T11:46:30.853Z  

```java

class Solution {
    public int maximumProduct(int[] nums) {
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        int min3 = Integer.MAX_VALUE;

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;

        for (int x : nums) {
            if (x < min1) {
                min3 = min2;
                min2 = min1;
                min1 = x;
            } 
            else if (x < min2) {
                min3 = min2;
                min2 = x;
            } 
            else if (x < min3) {
                min3 = x;
            }
            if (x > max1) {
                max3 = max2;
                max2 = max1;
                max1 = x;
            } 
            else if (x > max2) {
                max3 = max2;
                max2 = x;
            } 
            else if (x > max3) {
                max3 = x;
            }
        }

        int ans = Math.max(
            min1 * min2 * max1,
            max1 * max2 * max3
        );

        return ans;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-three-numbers/)