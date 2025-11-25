package com.ncu;

public class Triangle {
    int a;
    int b;
    int c;

    Triangle() {
        a = 3;
        b = 4;
        c = 5;
    }

    public int findPerimeter(int a, int b, int c) {
        return a + b + c;
    }

    public double findArea(int a, int b, int c) {
        int s = (a + b + c) / 2; 
        double r = Math.pow(s * (s - a) * (s - b) * (s - c), 0.5);
        return r;
    }

    public static void main(String[] args) {
        Triangle t = new Triangle();
        System.out.println("Perimeter of triangle: " + t.findPerimeter(3, 4, 5));
        System.out.println("Area of triangle: " + t.findArea(3, 4, 5));
    }
}
