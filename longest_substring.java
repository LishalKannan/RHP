import java.io.*;
import java.util.*;

public class Main{
    static boolean isVowel(char c){
        c=Character.toLowerCase(c);
        if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') return true;
        return false;
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String s=sc.next();
        HashMap<Integer,Integer> m=new HashMap<>();

        m.put(0,-1);

        int maxLen=0;
        int vc=0;

        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                if(isVowel(s.charAt(i))) vc++;
                else vc--;
            }

            if(m.containsKey(vc)){
                int len=i-m.get(vc);
                maxLen=Math.max(maxLen,len);
            }
            else{
                m.put(vc,i);
            }
        }

        System.out.println(maxLen);
    }
}
