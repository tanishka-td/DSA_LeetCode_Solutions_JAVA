# 80. Remove Duplicates from Sorted Array II

## Intuition
Here, each element can appear at most twice.

Since the array is already sorted, duplicates are next to each other. We can use ans as the position where the next valid element should be placed.

The key observation is:

If nums[i] > nums[ans - 2], then nums[i] can safely be added.

Why ans - 2?

Because we are allowed to keep two copies of each number. If the current number is greater than the element two positions behind, it means it won't create a third copy.

## Approach
Traverse the sorted array.
For every nums[i]:
    if (ans < 2 || nums[i] > nums[ans - 2])

- If ans < 2, always keep the element because the first two elements are allowed.
- Otherwise, compare with nums[ans - 2].
- If the current number is greater, it means we haven't already kept two copies of it, so place it at nums[ans].

## Algorithm
1. Set ans = 0.
2. Traverse nums.
3. If ans < 2, keep the current element.
4. Otherwise, check:
    nums[i] > nums[ans - 2]
5. If true, store:
    nums[ans++] = nums[i];
6. Return ans.

## Time Complexity
O(n) — one traversal.

## Space Complexity
O(1) — modification is done in-place.

## Key Idea
Because duplicates are sorted together, compare the current element with the element two positions behind the write pointer. If it's greater, it won't create a third duplicate.