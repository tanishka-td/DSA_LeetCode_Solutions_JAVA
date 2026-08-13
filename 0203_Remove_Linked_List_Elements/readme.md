# 203. Remove Linked List Elements

## Intuition
We need to remove all nodes whose value is equal to val.

In a linked list, removing a node means changing the next pointer of the previous node to skip the unwanted node.

The problem is that the head has no previous node. So we create a dummy node before the head, which makes the head behave like every other node.

## Approach
Create:
    dummy → head → ...
Use dummy to traverse the list.

For every node, look at dummy.next:
- If dummy.next.val == val, skip that node:
    dummy.next = dummy.next.next;

- Otherwise, move forward:
    dummy = dummy.next;

The inner loop is useful because multiple unwanted nodes can occur consecutively. We keep checking the same dummy.next until it is no longer equal to val.

Finally, return dummyHead.next, because the dummy node itself isn't part of the answer.

## Algorithm
1. Create a dummy node pointing to head.
2. Set a pointer current to the dummy.
3. While current.next exists:
    - If current.next.val == val, remove it by changing current.next.
    - Otherwise, move current forward.
4. Return dummy.next.

## Time Complexity
O(n) — every node is visited at most once.

## Space Complexity
O(1) — only a few pointers are used.

## Key Idea
Use a dummy node to make deletion of the head easy, then skip every node whose value equals val.