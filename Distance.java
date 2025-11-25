package com.ncu;

public class Distance {
     double x;
     double y;

    public Distance(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double findDistance(Distance d) {
        double a = Math.pow(d.x - this.x, 2);
        double b = Math.pow(d.y - this.y, 2);
        return Math.sqrt(a + b);
    }
    public static void main(String[] args){
        Distance point1 = new Distance(2.5, 4.0);
        Distance point2 = new Distance(6.5, 9.0);
        double result = point1.findDistance(point2);
        System.out.printf("Distance between two points = %.2f\n", result);
    }
}