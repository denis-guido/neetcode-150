# 002. Valid Anagram

**Difficulty:** Easy

Given two strings, decide if both use exactly the same letters, each one the same number of times. The order of the letters does not matter.

## Approach

If the strings have different lengths, return `false` right away. If not, count the letters of each string with a `HashMap` and compare the counts. If any count is different, return `false`. If the loop ends, return `true`.

It is enough to go through `countS`. The lengths are equal, so if `t` has an extra letter, it must have fewer of some letter from `s`. The loop finds that missing letter.

## Complexity

- **Time:** O(n) on average, where n is the length of each string, because we visit each letter once and each map operation takes O(1) on average.
- **Space:** O(k), where k is the number of different characters. If there are only 26 lowercase letters, this is O(1).

## Alternatives

- **Sorting:** sort both strings and check if they are equal. O(n log n) time.
- **Array of counts:** use an `int[26]` instead of the maps. O(n) time, but it only works for lowercase English letters.

## What I learned

- The first step is to check that the lengths are equal. If they are not, the strings cannot have the same letters.
- `getOrDefault()` is a method of the `Map` interface. It returns the value of a key, or a default value if the key does not exist.
- With `countLetters()`, both strings use the same method, which makes the code simpler.
