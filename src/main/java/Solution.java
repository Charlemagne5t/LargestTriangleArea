class Solution {
    public double largestTriangleArea(int[][] points) {
        int n = points.length;
        double res = 0.0;
        for(int i = 0; i < n - 2; i++){
            for(int j = i + 1; j < n- 1; j++) {
                for(int k = j + 1; k < n; k++) {
                   res =  Math.max(res, area(len(points[i], points[j]), len(points[j], points[k]), len(points[k], points[i])) );
                }
            }
        }

        return res;
    }

    double area(double a, double b, double c) {
        if((a + b == c ) || (a + c) == b || (b + c) == a){
            return 0.0;
        }
        double hp = (double)(a + b + c) / 2;
        double val = (double)hp * (hp - a) * (hp - b) * (hp - c);
        if (val <= 0) return 0.0;
        double res = Math.sqrt(val);
        
        return res;
    }
    double len(int[] p1, int[] p2) {
        return Math.sqrt(Math.abs((double)p1[0] - p2[0]) * Math.abs(p1[0] - p2[0]) + Math.abs(p1[1] - p2[1]) * Math.abs(p1[1] - p2[1]) );
    }
}