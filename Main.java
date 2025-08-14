package DesafiosJava.lettcode_2390;

import java.util.Stack;

public class Main {
    public static void main(String[] args){

        String s = "leet**cod*e";
        Stack<Character> stack = new Stack<Character>();
        StringBuilder result = new StringBuilder();
        for(int i = 0; i < s.length() ; i++){
            if(s.charAt(i) != '*'){
                stack.push(s.charAt(i));

            }else{
                stack.pop();
            }

        }

        for (Character c : stack){
            result.append(c);
        }

        System.out.println("resulatado: "+result);


    }
}
