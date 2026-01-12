public class L3000 {
    public int areaOfMaxDiagonal(int[][] dimensions) {
        double maxDiag =0;
        int maxArea=0;
        for(int i=0;i<dimensions.length;i++){
            int l = dimensions[i][0];
            int w = dimensions[i][1];

            double diagonal = Math.sqrt(l*l + w*w);
            int area = l*w;
            if(diagonal>maxDiag || (diagonal == maxDiag && area>maxArea)){
                maxDiag = diagonal;
                maxArea = area;
            }
        }
        return maxArea;
    }
}
