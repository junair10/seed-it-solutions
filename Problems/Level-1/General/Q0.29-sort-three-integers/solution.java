/**
 * Problem: Q0.29 - Sort Three Integers
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();

      if(a>b){int t=a;a=b;b=t;}
      if(b>c){int t =b;b=c;c=t;}
      if (a>b){int t=a; a=b;b=t;}

      System.out.println(a+" "+b+" "+c);
   } 
}
