package Lessons.Constructor.Circle2;

public class Circle
{
    private double radius ;
    private String color;

    public Circle(double r, String s)
    {
        radius = r;
        color = s;
    }
    public Circle()
    {
        radius = 1;
        color = "red";
    }

    public void setRadius(double r)
    {
        radius = r;
    }
    public double getRadius()
    {
        return radius;
    }

    public void setRadius(String s)
    {
        color = s;
    }
    public String getColor()
    {
        return color;
    }

    public double computeArea()
    {
        return Math.PI * Math.pow(radius, 2);
    }
    public double computeDiameter()
    {
        return 2*radius;
    }
    public double computePerimeter()
    {
        return 2*Math.PI * radius;
    }
    public String toString()
    {
        return ("Radius: " +radius+ "Color: "+color);
    }
}
//99% of the time in Java, you have 2 constructor, one with an argument and the other is a Default constructor.
//The number of arguments in the constructor depends on the number of instance variable.

/*
MODIFIERS: (inheritance)
    -private means only i can see the document
    -public means anyone on the globe can see it
    -protected means it will only available to a specific group
    -default(package) means anyone in sheridan can see it.
 */
