 import java.util.Scanner;

 public class j
 {
// {
//     public static void main(String args[]){
//     String ta ="A";
//     ta=ta.concat("B");
//     String tb = "c";
//     ta = ta.concat(tb);
//     ta.replace('c','D');
//     ta = ta.concat(tb);
//     System.out.println(ta);
//     }
// public static void main(String args[])
// {
//     int[]x = new int [2];
//     System.out.println(x);
// } 
 public static void main(String args[])
 {
Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();

        for (int i = 0; i < s.length(); i++) 
        { 
            int count = 0;

            for (int j = 0; j < s.length(); j++) 
            {
                if (s.charAt(i) == s.charAt(j)) 
                {
                    count++;
                }
            }

            if (count == 1)
            {
                System.out.println(s.charAt(i));
                break; 
            }
        }
    }
 }