package com.ncu;
import java.util.Scanner;

public class Complex {
    double real;
    double imag;

    Complex(double real, double imag) {
        this.real = real;
        this.imag = imag;
    }

    void add(Complex c) {
        double r = this.real + c.real;
        double i = this.imag + c.imag;
        System.out.println("Sum = " + r + " + i" + i);
    }

    void sub(Complex c) {
        double r = this.real - c.real;
        double i = this.imag - c.imag;
        System.out.println("Difference = " + r + " + i" + i);
    }

    void multiply(Complex c) {
        double r = (this.real * c.real) - (this.imag * c.imag);
        double i = (this.real * c.imag) + (this.imag * c.real);
        System.out.println("Product = " + r + " + i" + i);
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter real part of 1st complex number:");
        double a = s.nextDouble();
        System.out.println("Enter imaginary part of 1st complex number:");
        double b = s.nextDouble();
        Complex c1 = new Complex(a, b);

        System.out.println("Enter real part of 2nd complex number:");
        double c = s.nextDouble();
        System.out.println("Enter imaginary part of 2nd complex number:");
        double d = s.nextDouble();
        Complex c2 = new Complex(c, d);

        c1.add(c2);
        c1.sub(c2);
        c1.multiply(c2);
    }
}