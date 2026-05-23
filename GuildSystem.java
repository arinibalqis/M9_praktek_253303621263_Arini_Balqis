// File: GuildSystem.java

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class GuildSystem {

    public static void main(String[] args) {

        // =========================
        // IMPLEMENTASI SET
        // =========================
        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // Data dobel tidak akan ditambahkan lagi

        // =========================
        // IMPLEMENTASI LIST
        // =========================
        ArrayList<String> loginHistory = new ArrayList<>();

        loginHistory.add("A01 logged in");
        loginHistory.add("A02 logged in");

        // =========================
        // IMPLEMENTASI MAP
        // =========================
        HashMap<String, String> memberJob = new HashMap<>();

        memberJob.put("A01", "Sniper");
        memberJob.put("A02", "Healer");

        // =========================
        // OUTPUT
        // =========================

        // Print ukuran Set
        System.out.println("Jumlah Registered ID: " + registeredID.size());

        // Looping List
        System.out.println("\nLogin History:");
        for (String history : loginHistory) {
            System.out.println(history);
        }

        // Mengambil value/job berdasarkan key ID "A02" dari HashMap
        System.out.println("\nJob A02: " + memberJob.get("A02"));
    }
}