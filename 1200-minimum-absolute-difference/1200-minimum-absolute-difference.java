class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        Arrays.sort(arr);
        int min=Integer.MAX_VALUE;
        List<List<Integer>> res=new ArrayList<>();
        for(int i=0;i<arr.length-1;i++){
            int diff=arr[i+1]-arr[i];
            List<Integer> l=new ArrayList<>();
            if(diff<min){
                min=diff;
                res.clear();
                l.add(arr[i]);
                l.add(arr[i+1]);
                res.add(l);
            }
            else if(diff==min){
                l.add(arr[i]);
                l.add(arr[i+1]);
                res.add(l);
            }
        }
        return res;
    }
}