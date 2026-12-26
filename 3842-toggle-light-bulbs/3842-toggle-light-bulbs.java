class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean arr[] = new boolean[100];

        for(int num:bulbs){
            // if(arr[num-1] == true){
            //     arr[num-1] = false;
            // }else{
            //     arr[num-1] = true;
            // }
            arr[num - 1] = arr[num - 1] ? false : true;
        }

        for(int i = 0; i<arr.length; i++){
            if(arr[i] == true){
                list.add(i+1);
            }
        }

        return list;
    }
}