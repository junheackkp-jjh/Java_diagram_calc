package com.jjh.domain.util;

public class ShapeUtil {
  // @param radius : 반지름
  // @return : 넓이
  public static double calculateCircleArea(double radius) {
    return Math.PI * radius * radius;
  }

  // @param width : 가로
  // @param height : 세로
  // @return : 넓이
  public static double calculateRectangleArea(double width, double height) {
    return width * height;
  }

  // @param base : 밑변
  // @param height : 세로
  // @return : 넓이
  public static double calculateTriangleArea(double base, double height) {
    return (base * height) / 2.0;
  }
}
