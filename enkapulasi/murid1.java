/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.enkapulasi;

/**
 *
 * @author Bravo 15
 */
class student1 {
    private String name;
    private int score;

    public student1(String name, int score) {
        this.name = name;
        setScore(score);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus 0 - 100");
        }
        this.score = score;
    }
}

public class murid1 {
    public static void main(String[] args) {
        student1 s1 = new student1("farka", 0);
        System.out.println(s1.getName() + ": " + s1.getScore());

        try {
            s1.setScore(90);
        } catch (IllegalArgumentException e) {
            System.out.println("Error saat membuat student: " + e.getMessage());
        }

        System.out.println("Nilai akhir: " + s1.getScore());
    }
}

