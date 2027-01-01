class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        int i=0;
        for(int num:nums){
            if(hm.containsKey(num)){
                if(i-hm.get(num)<=k)
            {
                return true;
            }}
            hm.put(num,i);
            i++;
        }
        return false;
    }
}