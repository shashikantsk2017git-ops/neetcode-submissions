class Solution {
    public int[][] merge(int[][] intr) {
        Arrays.sort(intr, Comparator.<int[]>comparingInt(obj -> obj[0]).thenComparingInt(obj -> obj[1]));

        int ind = 0;
        intr[ind][0] = intr[ind][0];
        intr[ind][1] = intr[ind][1];

        for(int i = 1; i < intr.length; i++) {
            if(intr[ind][1] < intr[i][0] ) {
                ind++;
                intr[ind][0] = intr[i][0];
                intr[ind][1] = intr[i][1];
            } else {
                intr[ind][1] = Math.max(intr[ind][1], intr[i][1]);
            }
        }
        return Arrays.copyOfRange(intr, 0, ind+1);
    }
}
