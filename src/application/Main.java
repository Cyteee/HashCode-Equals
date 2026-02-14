package application;

import model.Client;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Client c1 = new Client("Marcelo", "marcelo1234@gmail.com");
        Client c2 = new Client("Gustavo", "gustavo4321@gmail.com");

        String s1 = "Test";
        String s2 = "Test";

        String s3 = new String("Canceled");
        String s4 = new String("Canceled");

        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
        System.out.println(c1.equals(c2));
        System.out.println(c1 == c2);
        System.out.println(s1 == s2);
        System.out.println(s3 == s4);

        sc.close();
    }
}