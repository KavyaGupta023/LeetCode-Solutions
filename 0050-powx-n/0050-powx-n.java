class Solution {
    public double func(double x,int n){
        if(n==0)
        return 1.0;
        double half= func(x,n/2);
        if(n%2==0)
        return half*half;
        else
        return half*half*x;

    }
    public double myPow(double x, int n) {
        if(n<0){
            n=-n;
            double ans=1/func(x,n);
            return ans;
        }
        double ans=func(x,n);
        return ans;

    }
}