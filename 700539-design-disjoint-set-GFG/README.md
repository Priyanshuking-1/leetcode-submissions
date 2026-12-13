# [Design Disjoint Set](https://www.geeksforgeeks.org/problems/disjoint-set-union-find/1)
## Medium
Given n elements numbered from 0 to n-1, initially each element belongs to its own group and is its own representative. You are also given a 2D array queries[][], where each query is of one of the following forms:[1, x, y]: Merge the group containing element x into the group containing element y. After merging, the representative of the resulting group must be the representative of the group containing y.[2, x]: Find the representative of the group containing element x.Return the representatives for all queries that ask for a representative, in the order they appear.Note: The representative of a group is its root, i.e., the element whose parent is itself. Initially, every element is its own representative.Examples:Input: n = 5, queries[][] = [[2, 4], [2, 1], [1, 3, 1], [2, 3]]
Output: [4, 1, 1]
Explanation:
[2, 4]: The representative of 4 is 4.
[2, 1]: The representative of 1 is 1.
[1, 3, 1]: The group containing 3 is merged into the group containing 1.
[2, 3]: The representative of 3 is now 1.Input: n = 6, queries[][] = [[1, 2, 3], [1, 4, 5], [2, 2], [2, 3], [1, 3, 5], [2, 2]]
Output: [3, 3, 5]
Explanation:
[1, 2, 3]: The representative of 2 becomes 3.
[1, 4, 5]: The representative of 4 becomes 5.
[2, 2]: The representative of 2 is 3.
[2, 3]: The representative of 3 is 3.
[1, 3, 5]: The group containing 3 is merged into the group containing 5.
[2, 2]: The representative of 2 is 5.
