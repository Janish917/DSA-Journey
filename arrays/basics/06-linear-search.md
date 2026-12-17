# Linear Search

- **Source:** Striver A2Z, Arrays, Easy
- **Problem:** Given an array `nums` and an integer `target`, return the smallest index where `target` appears, or `-1` if it isn't there.

## Pattern
- Brute force: scan once from the left.
- Signal: the array isn't sorted, so any element could be the answer.

## Approach
- Loop from index 0 to n-1.
- Return `i` at the first match, which is the smallest index.
- After the loop, return `-1`.

## Complexity
- Time: O(n)
- Space: O(1)

## Why not something faster
- Sorting costs O(n log n) and scrambles the original indices.
- Binary search needs a sorted array.
- Any element might be the match, so O(n) is the lower bound here.

## Edge cases
- Target not present gives `-1`.
- Duplicates: return the first one.
- Single-element array.
