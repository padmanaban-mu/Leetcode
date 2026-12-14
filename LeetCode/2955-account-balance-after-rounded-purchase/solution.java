class Solution {
    public int accountBalanceAfterPurchase(int p) {
        int remove=(int)(((p+5)/10)*10);
        
        return 100-remove;
    }
}
