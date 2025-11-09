/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.enkapulasi;

/**
 *
 * @author Bravo 15
 */
final class immuTableStudent {
    private final String name;
    private final int score;

    public immuTableStudent(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Nilai harus 0 - 100");
        }
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

     public immuTableStudent withAddedScore(int delta) {
        int newScore = Math.min(100, Math.max(0, score + delta));
        return new immuTableStudent(name, newScore);
    }
}

public class studentRunner4{
    public static void main(String[] args) {
        immuTableStudent s1 = new immuTableStudent("Kinich", 70);
        immuTableStudent s2 = s1.withAddedScore(10);
        System.out.println(s1.getName() + " awal: " + s1.getScore());
        System.out.println(s2.getName() + " setelah: " + s2.getScore());
    }
}
