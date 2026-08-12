# Number of Islands - Java

## Problem Statement

Given a 2D grid consisting of `'1'` (land) and `'0'` (water),
find the number of islands.

An island is formed by connecting adjacent lands horizontally
or vertically.

## Example

### Input

[
  ['1','1','1','1','0'],
  ['1','1','0','1','0'],
  ['1','1','0','0','0'],
  ['0','0','0','0','0']
]

### Output

1

## Explanation

All the connected `'1'` cells form one island.

Therefore, the total number of islands is 1.

## Approach

This solution uses Depth-First Search (DFS).

1. Traverse every cell in the grid.
2. When a land cell `'1'` is found, increase the island count.
3. Start DFS from that cell.
4. Mark every connected land cell as `'0'`.
5. Continue traversing the grid.
6. Every new unvisited land cell represents a new island.

DFS checks all four directions:

- Up
- Down
- Left
- Right

## Complexity

- Time Complexity: O(m × n)
- Space Complexity: O(m × n) in the worst case due to recursion

Where:
- `m` = number of rows
- `n` = number of columns

## Language

Java

## Algorithm

Depth-First Search (DFS)

## Author

M. Pallavi
