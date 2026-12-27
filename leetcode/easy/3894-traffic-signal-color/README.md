# Traffic Signal Color

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer `timer` representing the remaining time (in seconds) on a traffic signal.

The signal follows these rules:

- If `timer == 0`, the signal is `"Green"`
- If `timer == 30`, the signal is `"Orange"`
- If `30 < timer <= 90`, the signal is `"Red"`

Return the current state of the signal. If none of the above conditions are met, return `"Invalid"`.

 

Original
Java
 **Example 1:** 

 **Input:** timer = 60

 **Output:** "Red"

 **Explanation:** 

Since `timer = 60`, and `30 < timer <= 90`, the answer is `"Red"`.

 **Example 2:** 

 **Input:** timer = 5

 **Output:** "Invalid"

 **Explanation:** 

Since `timer = 5`, it does not satisfy any of the given conditions, the answer is `"Invalid"`.

 

 **Constraints:** 

- `0 <= timer <= 1000`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 20.61%)  
**Memory:** 42.8 MB (beats 67.04%)  
**Submitted:** 2026-12-27T14:40:10.154Z  

```java
class Solution {
    public String trafficSignal(int timer) {
        String ans =new String();

        if(timer==0){
            ans ="Green";

        }else if( timer ==30){
            ans ="Orange";
        }else if(30<timer && timer<=90){
            ans="Red";
        }else{
            ans ="Invalid";
        }
        return ans;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/traffic-signal-color/)