class Solution {
    public boolean isPalindrome(String s) {
      int l=0,r=s.length()-1;
      while(l<=r){
        while(!isAlphaNumeric(s.charAt(l)) && l<r) l++;
        while(!isAlphaNumeric(s.charAt(r)) && l<r) r--;

        if(Character.toLowerCase(s.charAt(l))!= Character.toLowerCase(s.charAt(r))) return false;
        l++;
        r--;
      }  
      return true;
    }
    public boolean isAlphaNumeric(char ch){
        return ((ch>=48&&ch<=57) || (ch>=65 && ch<=90) || (ch>=97 && ch<=122));
    }
}
