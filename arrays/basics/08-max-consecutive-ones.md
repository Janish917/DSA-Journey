# Max Consecutive Ones (LeetCode 485)

## Problem
Given a binary array `nums`, return the maximum number of consecutive 1s.

## Approach
- Use `count` for the current streak of 1s.
- When a 0 appears, update `max` and reset `count`.
- After the loop, compare once more in case the array ends with 1s.

## Complexity
- Time: O(n)
- Space: O(1)

## What I learned
The last streak has no 0 after it, so it must be checked after the loop.
