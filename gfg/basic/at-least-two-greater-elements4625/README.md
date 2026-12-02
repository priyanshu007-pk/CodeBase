# At Least Two Greater

![Difficulty](https://img.shields.io/badge/Difficulty-Basic-red)

## Problem

Given an array arr of distinct elements, the task is to return an array of elements that have at least two greater elements.

 **Examples:** 

```
Input: arr[] = [2, 8, 7, 1, 5]
Output: [1, 2, 5] 
Explanation: Here we return an array contains 1, 2, 5 and we leave two greatest elements 7 & 8. 
```

```
Input: arr[] = [7, -2, 3, 4, 9, -1]
Output: [-2, -1, 3, 4]
Explanation:  Here we return an array contains -2,  -1,  3,  4 and we leave two greatest elements 7 & 9. 
```

## Solution

**Language:** Java  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-12-02T18:20:46.769Z  

```java
class Solution {
    public ArrayList<Integer> findElements(int[] arr) {
        // code here
        ArrayList<Integer> list =new ArrayList<>();
        int h1 =Integer.MIN_VALUE;
        int h2 =Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>h1){
                h2=h1;
                h1=arr[i];
            }
            else if(arr[i]>h2){
                h2=arr[i];
            }
            
           
        }
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i] !=h1 && arr[i]!=h2){
                list.add(arr[i]);
            }
        }
        return list;
       
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/at-least-two-greater-elements4625/1)