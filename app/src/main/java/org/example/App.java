package org.example;

public class App {
  public static void main(String[] args) {
    Factorizer factorizer = new Factorizer();
    System.out.println(factorizer.primeFactors(100));
    System.out.println(factorizer.primeFactors(9));
    System.out.println(factorizer.primeFactors(1));
  }
}
