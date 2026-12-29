class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        if(prerequisites == null || prerequisites.length == 0 ) return true;

        Map<Integer, List<Integer>> map = new HashMap<>();
        int[] indegree = new int[numCourses];
        //pr[0] -- dependent pr[1] --independent
        for(int[] pr : prerequisites){
            indegree[pr[0]]++;
            if(!map.containsKey(pr[1])){
                map.put(pr[1], new ArrayList<>());
            }
            map.get(pr[1]).add(pr[0]);
        }

        int count = 0;
        Queue<Integer> q = new LinkedList<>();
        //Adding independent nodes.
        for(int i=0; i<indegree.length;i++){
            if(indegree[i] == 0){
                q.add(i);
                count++;
            }
        }


        while(!q.isEmpty()){
            int curr = q.poll();
            List<Integer> child = map.get(curr);
            if(child!=null){
                for(Integer c: child){
                    indegree[c]--;
                    if(indegree[c]==0){
                        q.add(c);
                        count++;
                        if(count == numCourses) return true;
                    }
                }
            }
        }
return false;
    }
}
