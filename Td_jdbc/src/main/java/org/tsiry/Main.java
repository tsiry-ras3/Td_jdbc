package org.tsiry;

import java.time.Instant;

public class Main {
    public static void main(String[] args) {
        DataRetriever dataRetriever = new DataRetriever();
        System.out.println("Toutes les categories :" + "\n" + dataRetriever.getAllCategories());

        System.out.println("\n" +"======-----------------=====" + "\n");
        System.out.println("Page 1, size 10 : " + dataRetriever.getProductList(1,10));
        System.out.println("Page 1, size 5 : " + dataRetriever.getProductList(1,5));
        System.out.println("Page 1, size 3 : " + dataRetriever.getProductList(1,3));
        System.out.println("Page 2, size 2 : " + dataRetriever.getProductList(1,2));


        System.out.println("\n" +"======-----------------=====" + "\n");
        System.out.println(dataRetriever.getProductsByCriteria("Dell", null, null, null));
        System.out.println(dataRetriever.getProductsByCriteria(null, "info", null, null));
        System.out.println(dataRetriever.getProductsByCriteria("iPhone", "mobile", null, null));
        System.out.println(dataRetriever.getProductsByCriteria(null, null, Instant.parse("2024-02-01T00:00:00Z"), Instant.parse("2024-03-01T00:00:00Z")));
        System.out.println(dataRetriever.getProductsByCriteria("Samsung", "bureau", null, null));
        System.out.println(dataRetriever.getProductsByCriteria("Sony", "informatique", null, null));
        System.out.println(dataRetriever.getProductsByCriteria(null, "audio", Instant.parse("2024-01-01T00:00:00Z"), Instant.parse("2024-12-01T00:00:00Z")));
        System.out.println(dataRetriever.getProductsByCriteria(null, null, null, null));

        System.out.println("\n" +"======-----------------=====" + "\n");
        System.out.println(dataRetriever.getProductsByCriteria(null, null, null, null, 1, 10));
        System.out.println(dataRetriever.getProductsByCriteria("Dell", null, null, null, 1, 5));
        System.out.println(dataRetriever.getProductsByCriteria(null, "informatique", null, null, 1, 10));

    }
}
