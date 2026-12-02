class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> adjList = new ArrayList<>();
        for(int i =0; i<numCourses; i++) {
            adjList.add(new ArrayList<>());
        }

        for(int i=0; i<prerequisites.length; i++) {
            adjList.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }

        List<Boolean> res = new ArrayList<>();

        for(int[] query: queries) {
            Queue<Integer> q = new LinkedList<>();
            q.add(query[0]);
            boolean canReach = false;
            while(!q.isEmpty()) {
                int curr = q.poll();
                if(curr == query[1]) {
                    canReach = true;
                    break;
                } else {
                    for(int nei: adjList.get(curr)) {
                        q.offer(nei);
                    }
                }
            }
            res.add(canReach);
        }

        return res;
    }
}