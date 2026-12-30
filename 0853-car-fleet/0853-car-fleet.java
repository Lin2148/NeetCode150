class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int ret = 1;
        int n = position.length;
        int[][] cars = new int[n][2];
        for (int i=0; i<n; i++){
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }
        
        Arrays.sort(cars, (a,b) -> Integer.compare(b[0], a[0]));
        
        double[] arrive = new double[n];
        arrive[0] = (double)(target-cars[0][0])/cars[0][1];
        for(int i=1; i<n; i++){
            arrive[i] = (double)(target-cars[i][0])/cars[i][1];
            if (arrive[i] <= arrive[i-1]){
                arrive[i] = arrive[i-1];
            } else{
                ret++;
            }
        }
        return ret;

    }
}