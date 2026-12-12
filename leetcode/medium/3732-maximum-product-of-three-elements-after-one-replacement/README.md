# Maximum Product of Three Elements After One Replacement

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given an integer array `nums`.

You  **must**  replace  **exactly one**  element in the array with  **any**  integer value in the range `[-105, 105]` (inclusive).

After performing this single replacement, determine the  **maximum possible product**  of  **any three**  elements at  **distinct indices**  from the modified array.

Return an integer denoting the  **maximum product**  achievable.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [-5,7,0]

 **Output:**  3500000

 **Explanation:** 

Replacing 0 with -105 gives the array `[-5, 7, -105]`, which has a product `(-5)  *7*  (-105) = 3500000`. The maximum product is 3500000.

 **Example 2:** 

 **Input:**  nums = [-4,-2,-1,-3]

 **Output:**  1200000

 **Explanation:** 

Two ways to achieve the maximum product include:

- [-4, -2, -3] → replace -2 with 105 → product = (-4)  *105*  (-3) = 1200000.
- [-4, -1, -3] → replace -1 with 105 → product = (-4)  *105*  (-3) = 1200000.
The maximum product is 1200000.

 **Example 3:** 

 **Input:**  nums = [0,10,0]

 **Output:**  0

 **Explanation:** 

There is no way to replace an element with another integer and not have a 0 in the array. Hence, the product of all three elements will always be 0, and the maximum product is 0.

 

 **Constraints:** 

- 3 <= nums.length <= 105
- -105 <= nums[i] <= 105

## Solution

**Language:** Java  
**Runtime:** 4 ms (beats 95.45%)  
**Memory:** 96.6 MB (beats 69.09%)  
**Submitted:** 2026-12-12T11:20:09.165Z  

```java
class Solution {
    public long maxProduct(int[] nums) {
        long min =Integer.MAX_VALUE;
        long min2 = Integer.MIN_VALUE;
        long max =Integer.MIN_VALUE;
        long max2 =Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i]<min){
                min2 =min;
                min =nums[i];
                
            }else if (nums[i] < min2) {
                min2 = nums[i];
            }
             if(nums[i]>max){
                max2 =max;
                max =nums[i];
                
            }else if (nums[i] > max2) {
                max2 = nums[i];
            }
        }
        long ans=Math.max(Math.abs(min*min2),Math.max(Math.abs(max*max2),Math.abs(max*min)));
        return ans*100000;


    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)