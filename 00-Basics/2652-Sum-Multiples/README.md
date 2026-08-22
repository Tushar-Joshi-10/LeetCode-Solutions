# 2652. Sum Multiples

**Difficulty:** Easy

**Primary Topic:** Basics

**Language:** Java

## Problem

Given a positive integer `n`, find the sum of all integers in the range `[1, n]` that are divisible by `3`, `5`, or `7`.

## Approach

Traverse all numbers from `1` to `n`.

For each number:
1. Check whether it is divisible by `3`, `5`, or `7`.
2. If it is divisible by at least one of them, add it to `sum`.
3. Return the final sum.

## Complexity

- **Time Complexity:** `O(n)`
- **Space Complexity:** `O(1)`

## Key Learning

This problem practices:
- `for` loop
- Modulo operator `%`
- Conditional statements
- Accumulating a result using a variable