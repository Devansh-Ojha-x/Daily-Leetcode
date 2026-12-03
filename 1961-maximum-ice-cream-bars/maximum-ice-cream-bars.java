import java.util.*;
class Solution {
    public int maxIceCream(int[] costs, int coins) {
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int x=0;
        for(int cost:costs)
        {
            pq.add(cost);
        }
        for(int i=0;i<costs.length;i++){
            coins=coins-pq.peek();
            if(coins>=0) {
                pq.remove();
                x++;
            }
            else{
                break;
            }
        }
        return x;
    }
}