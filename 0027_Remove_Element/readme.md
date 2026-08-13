# 27. Remove Element

## Intuition
We need to remove all occurrences of val from the array in-place.

We don't actually need to physically delete elements. Instead, we can overwrite the unwanted elements with the elements we want to keep.

The variable ans represents the next position where a valid element should be placed.

## Approach
Traverse the array from left to right.
For every nums[i]:
- If it is not equal to val, copy it to nums[ans].
- Then increase ans.
- If it equals val, simply skip it.

At the end, ans is the number of elements that remain.

## Algorithm
- Set ans = 0.
- Traverse every element.
- If nums[i] != val:
    nums[ans] = nums[i];
    ans++;
- Return ans.

## Time Complexity
O(n) — one traversal of the array.

## Space Complexity
O(1) — no extra array is used.

## Key Idea

Use ans as a write pointer. Keep every element that isn't val and overwrite the unwanted elements.