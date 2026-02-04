class gurman1
{
    int length;
    int breadth;
    gurman1()
    {
        length=5;
        breadth=6;
    }
    int area()
    {
        int ra=length*breadth;
        return ra;
    }

}
public class gurman
{
    public static void main(String[] args)
    {
        gurman1 rect1=new gurman1();
        System.out.println("Area of rectangle is:"+rect1.area());
    }
}
