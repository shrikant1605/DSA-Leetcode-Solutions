class Solution {
    public int secondHighest(String s) {
        Set<Integer> list = new HashSet<>();
        for(char ch: s.toCharArray()){
            if(Character.isDigit(ch)){
                if(!list.contains(Integer.parseInt(String.valueOf(ch))))list.add(Integer.parseInt(String.valueOf(ch)));
            }
        }
        if(list.size()<2)return -1;
        int arr[] = new int[list.size()];
        int idx = 0;
        for(int i:list)arr[idx++] = i;
        Arrays.sort(arr);
        return arr[arr.length-2];
    }
}