/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum6dan7.inheritance;

/**
 *
 * @author Bravo 15
 */

class Account {
    String nomorAkun;   
    double saldo;       
    public Account(String nomorAkun, double saldo) {
        this.nomorAkun = nomorAkun;
        this.saldo = saldo;
    }
}

class SavingsAccount extends Account {
    double tingkatBunga; 

    public SavingsAccount(String nomorAkun, double saldo, double tingkatBunga) {
        super(nomorAkun, saldo);
        this.tingkatBunga = tingkatBunga;
    }

    void tambahBunga() {
        saldo += saldo * tingkatBunga;
        System.out.println("Bunga berhasil ditambahkan pada akun " + nomorAkun + 
                           ". Saldo sekarang: Rp" + String.format("%.2f", saldo));
    }
}

class CheckingAccount extends Account {
    double batasOverdraft; 

    public CheckingAccount(String nomorAkun, double saldo, double batasOverdraft) {
        super(nomorAkun, saldo);
        this.batasOverdraft = batasOverdraft;
    }
}
public class latihan2Bank {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SA12345-5", 100000, 0.05),
            new CheckingAccount("CA67890-5", 50000, 25000),
            new SavingsAccount("SA11111-5", 200000, 0.03),
            new CheckingAccount("CA22222-5", 75000, 30000)
        };

        for(Account acc : accounts){
            if(acc instanceof SavingsAccount){
                ((SavingsAccount)acc).tambahBunga();
            }
        }
    }
}
