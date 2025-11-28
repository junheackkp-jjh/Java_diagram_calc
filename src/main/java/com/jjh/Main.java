package com.jjh;

import com.jjh.domain.util.ShapeUtil;
import java.util.Scanner;
import java.util.TreeMap;

public class Main {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("== 도형 넓이 계산기 ==");

    while (true) {
      System.out.println("계산할 도형을 입력하세요 (circle, rectangle, triangle, exit): ");
      String cmd = sc.nextLine().toLowerCase();

      if (cmd.equals("circle")) {
        // 사용자에게 반지름 입력받기
        System.out.println("원의 반지름을 입력하세요: ");
        double radius = sc.nextDouble();
      }
    }
  }
}