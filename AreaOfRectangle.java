package com.ncu;
import java.util.Scanner;
public class AreaOfRectangle {
	int l;
	int b;
	AreaOfRectangle(int l,int b){
		this.l=l;
		this.b=b;
	}
	public int findArea() {
		return l*b;
		
	}
	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		int a,b;
		a=s.nextInt();
		b=s.nextInt();
		AreaOfRectangle r=new AreaOfRectangle(a,b);
		System.out.println("the area is "+r.findArea());
		
	}
}