/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.enkapulasi;

/**
 *
 * @author Bravo 15
 */
import java.util.ArrayList;
import java.util.List;

class tim {
    private List<school> anggota = new ArrayList<>();

    public void addAnggota(school s) {
        anggota.add(s);
    }

    public List<school> getAnggota() {
        return new ArrayList<>(anggota);
    }
}

public class team3 {
    public static void main(String[] args) {
        tim t = new tim();
        t.addAnggota(new school("Alice", 89));
        System.out.println("Anggota tim: " + t.getAnggota().size());
        System.out.println("");
        tim t2 = new tim();
        t2.addAnggota(new school("farka", 77));
        t2.addAnggota(new school("kinich", 85));
        System.out.println("Anggota tim: " + t2.getAnggota().size());
        
    }
}
