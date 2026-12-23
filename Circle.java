class Demo_Circle
{
    private int radius;
    final double pi=3.14;
     public Demo_Circle()
    {
        radius=4;
    }
     public Demo_Circle(int r)
    {
        radius=r;
    }
    
    public void area()
    {
        double a=pi*radius*radius;
        System.out.println("Area="+a);
    }
    public void Circumference()
    {
        double c=2*pi*radius;
        System.out.println("Circumference="+c);
    }
    public void setRadius(int r)
    {
        radius=r;
    }

}
class Circle
{
    public static void main(String args[])
    {
       Demo_Circle c= new Demo_Circle();
       Demo_Circle d=new Demo_Circle(4);
       c.area();
       c.Circumference();
       c.setRadius(7);
       c.area();
       c.Circumference();

    }
}