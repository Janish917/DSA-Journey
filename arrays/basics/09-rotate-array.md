# Rotate Array

- **Source:** Striver A2Z, Arrays, Medium
- **Problem:** Given an array `nums` and an integer `k`, rotate the array to the right by `k` steps, in place.

## Pattern
- Index mapping: after a right rotation by `k`, the element at index `i` moves to index `(i + k) % n`.
- Signal: "rotate", the answer is the same elements in a shifted order, and `n` is large.

## Approach 1: shift by one, `k` times (too slow)
- Save the last element in `temp`.
- Shift everything right by one, starting from the end.
- Put `temp` at index 0, and repeat `k` times.
- Time: O(n x k). Space: O(1).
- Result: correct answers but **TLE** on large inputs.

## Approach 2: extra array (accepted)
- `k = k % n` first.
- Create `result` of size `n`.
- Loop: `result[(i + k) % n] = nums[i]`.
- Loop again: copy `result` back into `nums`.
- Time: O(n). Space: O(n).

## Approach 3: reversal (to try next)
- Reverse the whole array.
- Reverse the first `k` elements.
- Reverse the remaining `n - k` elements.
- Time: O(n). Space: O(1).

## Why `k = k % n`
- Rotating `n` times brings the array back to the start.
- So only `k % n` rotations matter. For `n = 7`, `k = 10` is the same as `k = 3`.

## Edge cases
- `k > n`: `[1,2,3,4,5]`, `k = 7` gives `[4,5,1,2,3]`
- `k = 0`: array unchanged
- Single element: `[1]`, `k = 3` gives `[1]`

## Mistakes I made
- Forgot `k = k % n`, so `k > n` gave a wrong answer.
- Printed inside the method, which the judge doesn't want.
- Method is `void`, so the judge reads `nums`. I built `result` but forgot to copy it back into `nums`.
- Kept the old nested loop and the new `result` loop together in the same code.

## Redo
- [ ] Redo from scratch on 18 Dec, without looking at this
- [ ] Solve with the reversal method
