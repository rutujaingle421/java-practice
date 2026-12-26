import java.util.*;

class friend
{
    public static void main(String args[])
    {
        String a[]=new String [5];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter friends name:- ");
        for(int i=0;i<a.length;i++)
        {
            System.out.println("Enter "+(i+1)+" friend name:- ");
            a[i]=sc.nextLine();
        }
        System.out.println("Friends name:- ");
        for(int i=0;i<a.length;i++)
        {
         System.out.println(a[i]);
        }
    }
}