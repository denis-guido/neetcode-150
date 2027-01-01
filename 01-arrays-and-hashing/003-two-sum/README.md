# 003. Two Sum

**Difficulty:** Easy

Given a list of integers and a target, find the positions of two different elements that add up to the target.

## Approach

Go through the array once and keep a `HashMap` from each number to its index. For each number, calculate the difference `target - nums[i]` and look for it in the map. If it is there, return its index and the current index. If not, add the current number to the map and continue.

The search happens before adding the current number, so an element is never paired with itself. The saved index always comes first, so the smaller index is returned first. If there is no pair, return an empty array.

## Complexity

- **Time:** O(n) on average, because we visit each number at most once and each map operation takes O(1) on average.
- **Space:** O(n), because the map can hold almost every number before the pair is found.

## Alternatives

- **Brute force:** check every pair of numbers. O(n²) time, O(1) extra space.
- **Sorting and two pointers:** sort the numbers together with their original indices, then move one pointer from each end. O(n log n) time, O(n) space.

## What I learned

I learned how to use the `Map` interface in an optimal way for this type of problem, using the key, the value and `get()` to do fast searches.
