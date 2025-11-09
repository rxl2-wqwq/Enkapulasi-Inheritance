/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.enkapulasi;

/**
 *
 * @author Bravo 15
 */
class school {
    private String name;
    private int score;

    public school(String name, int score) {
        this.name = name;
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus 0 - 100");
        }
        this.score = score;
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

    public void addScore(int delta){
        int newScore = this.score + delta;
        if(newScore > 100){ newScore = 100;}
        this.score = newScore;
    }
    public void reduceScore(int delta){
        int newScore = this.score - delta;
        if(newScore < 0){ newScore = 0;}
        this.score = newScore;
    }
}

public class Student2 {
    public static void main(String[] args) {
        school s1 = new school ("farka", 80);
        System.out.println(s1.getName() + ": " + s1.getScore());
        s1.addScore(5);
        System.out.println("Setelah ditambah: " + s1.getScore());
        s1.reduceScore(10);

        System.out.println("Nilai akhir: " + s1.getScore());
    }
}
