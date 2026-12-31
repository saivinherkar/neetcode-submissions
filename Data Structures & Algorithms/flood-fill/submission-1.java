// Add the give index color in queue.
///Add only those image which are equal to oroginal color

class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {

        if(image == null || image.length==0) return image;
        int m = image.length;
        int n = image[0].length;
        int org = image[sr][sc];
        // FIX: Original and new color are the same
        if (org == color) return image;
        int dirs[][] = new int[][]{{0,1},{0,-1},{1,0},{-1,0}};

        Queue<int[]> q = new LinkedList<>();
        q.add(new int[]{sr,sc});

        image[sr][sc] = color; //Staring point with new color

        while(!q.isEmpty()){
            int[] curr = q.poll();
              for(int[] dir : dirs){
                int nr = curr[0] + dir[0];
                int nc = curr[1] + dir[1];
                if(nr>=0 && nr<m && nc>=0 && nc<n && image[nr][nc]==org){
                    q.add(new int[]{nr,nc});
                    image[nr][nc] = color;
                }
              }  

        }
return image;

    }
}