class Rectangle
{
   private int length,breadth;
   public Rectangle(int l,int b)
   {
    length=l;
    breadth=b;
   }
   public void area()
   {
    int area=length*breadth;
    System.out.println("Area="+area);
   }
   public void perimeter()
   {
    int per=2*(length+breadth);
    System.out.println("Perimeter="+per);
   }
}
class Demo
{
    public static void main(String args[])
    {
        Rectangle r=new Rectangle(10,20);
        r.area();
        r.perimeter();
    }
}