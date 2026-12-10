class Solution {
    public int divide(int dividend, int divisor) {
        if(divisor==0){
            throw new ArithmeticException("Division by zero");
        }
        if(dividend==Integer.MIN_VALUE && divisor==-1){
            return Integer.MAX_VALUE;
        }
     boolean d1=false;
     if((dividend<0 && divisor<0)||(dividend>=0 && divisor>=0)){
        d1=true;
     }
        long a=Math.abs((long)dividend);
        long b=Math.abs((long)divisor);
    long count=0;
     while(a>=b){
        int i=0;
       while(i<31 &&(b<<i)<=a){
        // System.out.println(b<<i);
        i++;
       }
       count+=1L<<(i-1);
       a=a-(b<<(i-1));
    //    System.out.println("new divident "+dividend);
     }
    if(d1){
        return (int)count;
    }
    return (int)(0-count);
    }
}
