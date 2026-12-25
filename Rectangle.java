import java.util.*;
class rectangleR
{
    double length,breadth;
    void area()
    {
        double a=length*breadth;
        System.out.println("Area= "+a);
    }
    void perimeter()
    {
        double p=2*(length+breadth);
        System.out.println("Perimeter= "+p);
    }
}
class Rectangle
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        rectangleR a[]=new rectangleR[5];
        for(int i=0;i<5;i++)
        {
            a[i]=new rectangleR();
            System.out.println("Enter details for Rectangle "+(i+1));
            System.out.println("Enter length:- ");
            a[i].length=sc.nextDouble();
            System.out.println("Enter breadth:- ");
            a[i].breadth=sc.nextDouble();

        }
         System.out.println("\nRectangle Details:- ");
         for(int i=0;i<5;i++)
         {
            System.out.println("Rectangle "+(i+1));
            a[i].area();
            a[i].perimeter();
         }
    }


}