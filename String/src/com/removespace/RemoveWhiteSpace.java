package com.removespace;

public class RemoveWhiteSpace {

	public static void main(String[] args) {
		System.out.println("=======Before Trim =====");
		String str = " Sakshi ";
		System.out.println(str);
		System.out.println("=======After Trim =====");
		str = str.trim();
		System.out.println(str);
	}
}
