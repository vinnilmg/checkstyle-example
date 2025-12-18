package com.vinnilmg.checkstyle_example.dto;


public record Person(
        String name,


        Integer age,
        Address address) {
    public static void method() {
        System.out.println("method()");



    }
}


