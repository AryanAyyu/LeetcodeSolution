class Solution {
    public int countKeyChanges(String s) {
        int count =0;
        String str = s.toLowerCase();
        for(int i=1;i<str.length();i++){
            if( str.charAt(i)!= str.charAt(i-1)){
                count++;
            }
        }
        return count;
    }
}