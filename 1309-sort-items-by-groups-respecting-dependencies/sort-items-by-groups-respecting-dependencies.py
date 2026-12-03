
from collections import defaultdict, deque

class Solution:
    def sortItems(self, n, m, group, beforeItems):
        
        for i in range(n):
            if group[i] == -1:
                group[i] = m
                m += 1

        groupGraph = defaultdict(list)
        itemGraph = defaultdict(list)

        groupIndegree = [0] * m
        itemIndegree = [0] * n

        for i in range(n):
            for prev in beforeItems[i]:

                if group[prev] == group[i]:
                    itemGraph[prev].append(i)
                    itemIndegree[i] += 1

                else:
                    groupGraph[group[prev]].append(group[i])
                    groupIndegree[group[i]] += 1

        def topoSort(graph, indegree, size):
            q = deque()

            for i in range(size):
                if indegree[i] == 0:
                    q.append(i)

            result = []

            while q:
                node = q.popleft()
                result.append(node)

                for nei in graph[node]:
                    indegree[nei] -= 1

                    if indegree[nei] == 0:
                        q.append(nei)

            if len(result) == size:
                return result

            return []

        groupOrder = topoSort(groupGraph, groupIndegree, m)

        if not groupOrder:
            return []

        itemOrder = topoSort(itemGraph, itemIndegree, n)

        if not itemOrder:
            return []

        groupItems = defaultdict(list)

        for item in itemOrder:
            groupItems[group[item]].append(item)

        answer = []

        for g in groupOrder:
            answer.extend(groupItems[g])

        return answer
