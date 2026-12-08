class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++) {
            if(!stack.isEmpty()) {
                if((Math.abs(stack.peek() -  s.charAt(i)) == 1 ) || (Math.abs(stack.peek() -  s.charAt(i)) == 25) ) {
                    stack.pop();
                }else {
                 stack.push(s.charAt(i));   
                }
            }else {
                stack.push(s.charAt(i));
            }
        }
        if(stack.isEmpty()) return "";
        while(!stack.isEmpty()) {
            sb.append(stack.pop());
        }

        return sb.reverse().toString();

    }
}