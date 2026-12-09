package javacore.day16;

public class StringPractice2 {
    public static void main(String[] args) {
        String s1="";
        int count=0,count1=0,count2=0;
        String s = "Java Programming";
        for(int i=s.length()-1;i>=0;i--){
            s1+=s.charAt(i);
        }
        System.out.println("Reverse:"+s1);
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='a'||s.charAt(i)=='A'||s.charAt(i)=='e'||s.charAt(i)=='E'
                    ||s.charAt(i)=='i'||s.charAt(i)=='I'||s.charAt(i)=='o'||s.charAt(i)=='O'||s.charAt(i)=='u'||s.charAt(i)=='U'){
                count++;
            }
            else{
                if(s.charAt(i)!=' ')
                count2++;
            }
            if(s.charAt(i)==' '){
                count1++;
            }
        }
        System.out.println("Number of vowels:"+count);
        System.out.println("Number of consonants:"+count2);
        System.out.println("Number of spaces:"+count1);
    }
}
