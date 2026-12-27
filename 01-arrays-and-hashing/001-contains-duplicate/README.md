# 001. Contains Duplicate

**Difficulty:** Easy

Given a list of integers, decide if any number appears more than once.

## Approach

Go through the array and add each number to a `HashSet`. If a number is already in the set, it is a duplicate, so return `true` right away. If the loop ends, all the numbers are different, so return `false`.

## Complexity

- **Time:** O(n) on average, because we visit each number at most once and each set operation takes O(1) on average.
- **Space:** O(n), because the set can hold every number when there are no duplicates.

## Alternatives

- **Brute force:** compare every pair of numbers. O(n²) time, O(1) extra space.
- **Sorting:** sort the array and compare neighbors. O(n log n) time. It uses less extra memory, but it changes the input order.

## What I learned

`set.add()` adds the element and also tells you if it was already there: it returns `false` when the element is a duplicate. This means a separate `contains()` check is not needed.
