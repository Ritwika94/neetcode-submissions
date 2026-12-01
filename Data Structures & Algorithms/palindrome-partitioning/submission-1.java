class Solution {
    List<List<String>> res = new ArrayList();
    public List<List<String>> partition(String s) {
        spilt(s, new ArrayList(),0, s.length());
        return res;
        
    }
    public void spilt(String s,List<String> list, int start,int end) {
        if(start == end){
            res.add(new ArrayList(list));
            return;
        }
        for(int i =start;i<end ;i++){
            String str =s.substring(start,i+1);
            if(isPalindrome(str)){
                list.add(str);
                spilt(s, list, i + 1,end);
                list.remove(list.size()-1);

            }
           
        
        }
        
    }
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}
