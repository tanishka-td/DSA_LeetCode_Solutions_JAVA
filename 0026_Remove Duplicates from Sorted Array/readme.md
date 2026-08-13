# 26. Remove Duplicates from Sorted Array

## Intuition
We need to keep only one copy of each element.

Since the array is sorted, all duplicates are next to each other. So whenever the current element is different from the previous element, we have found a new unique value.

We use ans as the position where the next unique element should be stored.

## Approach
Start with the first element as unique:
    int ans = 1;

Then traverse from index 1.
If:
    nums[i] != nums[i-1]

the current element is a new unique value, so place it at nums[ans] and increase ans.

## Algorithm
1. Set ans = 1.
2. Start traversing from index 1.
3. If nums[i] != nums[i-1]:
    - Store nums[i] at nums[ans].
    - Increment ans.
4. Return ans.

## Time Complexity
O(n)

## Space Complexity
O(1)

## Key Idea

Because the array is sorted, a value is unique whenever it differs from the previous value. Use ans as the write position for unique elements.