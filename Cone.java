public class Cone extends Shape {
    private final double r, h; // radius, height

    public Cone(double r, double h){ this.r = r; this.h = h; } // constructor initializes both

    public double surface_area(){ return Math.PI * r * (r + Math.sqrt(r*r + h*h)); } // πr(r+√(r²+h²))
    public double volume(){ return (1.0/3.0) * Math.PI * r * r * h; } // (1/3)πr²h

    public String toString(){ return "Cone:\nSurface Area = " + surface_area() + "\nVolume = " + volume(); } // print results
}


