class Solution {
    public int secondHighest(String s) {
        ArrayList<Integer> list = new ArrayList<>();
        for(int i = 0; i < s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int digit = Character.getNumericValue(s.charAt(i));
                if(!list.contains(digit)){

            
                
                    list.add(digit);
                }}}
                Collections.sort(list, Collections.reverseOrder());
                if(list.size() > 1){
                    return list.get(1);
                }
            else{
                return -1;
            }
        
    }
}