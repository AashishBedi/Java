/*
Task,Method
Get a char,           sb.charAt(index)
Change a char,        sb.setCharAt(index, 'x')
Add to end,           sb.append("text")
Insert at index,      sb.insert(index, 'x')
Delete char,          sb.deleteCharAt(index)
*/

import java.util.*;
public class StringsBuilder {
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());

        for(int i=0; i<sb.length(); i++){
            if(sb.charAt(i) == 'e'){
                sb.setCharAt(i, 'r');
            }
            if(sb.charAt(i) == 'w'){
                sb.setCharAt(i, 'p');
            }
        }
        sb.append(" text");
        System.out.println(sb);

        sc.close();
    }
}
