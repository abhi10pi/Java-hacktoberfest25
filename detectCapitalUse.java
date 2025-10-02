class Solution {
    public boolean detectCapitalUse(String word) {
        int cntC = 0;
        boolean first = true;
        boolean capital = false;
        for(int i=0;i<word.length();i++){
            char ch = word.charAt(i);
            if(first && Character.isUpperCase(ch)){
                capital = true;
                cntC++;
            }else if(Character.isUpperCase(ch)){
                cntC++;
            }
            first = false;
        }
        if(cntC == 1 && capital){
            return true;
        }
        if(cntC == word.length()){
            return true;
        }
        if(cntC == 0){
            return true;
        }
        return false;
    }
}
