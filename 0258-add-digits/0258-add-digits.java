class Solution {
    public int sum(int n){
        int ans=0;
        while(n>0){
            int ld=n%10;
            ans+=ld;
            n=n/10;
        }
        return ans;
    }
    public int addDigits(int num) {
        if(num==10) return 1;
        while(num>10){
            num=sum(num);
        }
        if(num==10) return 1;
        return num;
        
    }
}