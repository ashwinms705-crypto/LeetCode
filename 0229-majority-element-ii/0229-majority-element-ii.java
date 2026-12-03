class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> hm=new HashMap<>();
        for(int i:nums){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        int c=nums.length/3;
        List<Integer> l=new ArrayList<>();
        for(int i:hm.keySet()){
            if(hm.get(i)>c) l.add(i);
        }
        return l;
    }
}