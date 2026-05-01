package com.icalonics.collection_framework.java_app;

import java.util.ArrayList;

import com.icalonics.collection_framework.entity.Product;

	public interface JavaApp {
	    public static void execution() {
	        ArrayList<Object> al = new ArrayList<>();

	        al.add(10);
	        al.add(12.34);
	        al.add('j');
	        al.add(true);
	        al.add("java");
	        al.add(new Product(1, "Pencil", "Apasara", 29.99));

	        System.out.println(al);
	    }

		Object execution = null;
	}

