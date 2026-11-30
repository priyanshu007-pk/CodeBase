# Find the Mirror Exception

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `nums`.

An integer in `nums` is a  **Mirror Exception**  if reversing its digits (ignoring leading zeros) produces an integer that is not in `nums`.

Return the  **value**  of the Mirror Exception, or -1 if none exists.

It is guaranteed that  **at most**  one  **distinct**  value in `nums` is a Mirror Exception, even if it appears multiple times.

 

Original
Java
 **Example 1:** 

 **Input:**  nums = [19,18,18,18,91]

 **Output:**  18

 **Explanation:** 

- The distinct integers in nums are 18, 19, and 91.
- The reverse of 19 is 91, which is present in nums.
- The reverse of 91 is 19, which is present in nums.
- The reverse of 18 is 81, which is not present in nums.
- Therefore, 18 is the Mirror Exception.

 **Example 2:** 

 **Input:**  nums = [7]

 **Output:**  -1

 **Explanation:** 

- The reverse of 7 is 7 itself, which is present in nums.
- Therefore, no Mirror Exception exists, and we return -1.

 

 **Constraints:** 

- 1 <= nums.length <= 100
- 1 <= nums[i] <= 100
- It is guaranteed that at most one distinct value in nums is a Mirror Exception.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 100.00%)  
**Memory:** 46.3 MB (beats 100.00%)  
**Submitted:** 2026-11-30T15:21:51.328Z  

```java
class Solution {
    public int findMirrorException(int[] nums) {
        

        for(int i =0;i<nums.length;i++){
         int no =nums[i];
         int rev =0;
         while(no>0){
            rev = rev*10 + no%10;
            no =no/10;        
         }
        boolean found = false;
            for(int j = 0; j < nums.length; j++) {
                if(rev == nums[j]) {
                    found = true;
                    break;
                }
            }
            if(!found) {
                return nums[i];
            }
        }

        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/find-the-mirror-exception/)