# Second Largest Element

- **Source:** Striver A2Z, Arrays, Easy
- **Problem:** Given an array `nums`, return the second largest distinct element, or `-1` if it doesn't exist.

## Pattern
- Two passes: find the largest, then find the biggest value strictly smaller than it.
- Signal: sorting works but costs O(n log n) and breaks on duplicates.

## Approach
- Pass 1: find `largest`.
- Set `sLargest = Integer.MIN_VALUE` ("nothing found yet").
- Pass 2: update `sLargest` only if `nums[i] < largest` and `nums[i] > sLargest`.
- After the loop: if `sLargest` is still `Integer.MIN_VALUE`, return `-1`. Otherwise return `sLargest`.

## Complexity
- Time: O(n), about 2n steps
- Space: O(1)

## Why not sort
- Sorting is O(n log n).
- `[5, 5, 3]` sorted is `[3, 5, 5]`, so "second from last" gives `5`, which is wrong. The strict `<` check skips every copy of the largest.

## Edge cases
- Duplicates of the largest: `[8, 8, 7, 6, 5]` gives `7`
- Negatives: `[-3, -1, -2]` gives `-2`
- All equal: `[4, 4, 4]` gives `-1`
- Single element gives `-1`

## Mistakes I made
- Started `sLargest` at `0` and at `nums[0]`, and both fail on some inputs.
- Put the second loop inside the first by mistake.
- Wrote `=` instead of `==` in the final check.

## Redo
- [ ] Redo from scratch on 18 Dec, without looking at this
- [ ] Try the one-pass version (track `largest` and `sLargest` together)
