package edu.psu.se411.lab02;

public class Part1 {

    public static void main(String[] args) {
        Box name = new Box("Sara");
        Box grade = new Box(87);

        String first = (String) name.get();
        System.out.println("Name: " + first);

        String second = (String) grade.get();
        System.out.println("Grade: " + second);
    }
}
