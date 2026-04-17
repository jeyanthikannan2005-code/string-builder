
package javaapplication38;
import java.util.Scanner;
public class JavaApplication38 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a sentence :");
        String str=sc.nextLine();
        String words[]=str.split(" ");
        StringBuilder result=new StringBuilder();
        for(int i=0;i<words.length;i++)
        {
            StringBuilder temp=new StringBuilder(words[i]);
            temp.reverse();
            result.append(temp);
             if(i!=words.length-1)
            {
                result.append(" ");
            }
        }
        System.out.println("After modification :");
        System.out.println(result);
    }
}
