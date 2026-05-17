package com.mycompany.moviebooking;

import java.util.*;

class Movie {
    String name;
    String genre;
    String time;
    int price;

    // ✅ Constructor
    Movie(String name, String genre, String time, int price) {
        this.name = name;
        this.genre = genre;
        this.time = time;
        this.price = price;
    }
}

public class MovieBooking {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Movie> movies = new ArrayList<>();

        movies.add(new Movie("With Love", "Romantic", "7:30 PM", 150));
        movies.add(new Movie("LIK", "Romantic", "7:30 PM", 180));
        movies.add(new Movie("Our Fault", "Drama", "8:30 PM", 200));
        movies.add(new Movie("3", "Romantic", "7:30 PM", 150));
        movies.add(new Movie("Dear Comrade", "Action", "7:30 PM", 200));
        movies.add(new Movie("Dragon", "Action", "8:30 PM", 170));
        movies.add(new Movie("Vikram", "Action", "7:30 PM", 200));

        System.out.println("🎬 Movie List:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).name);
        }

        System.out.print("Select movie number: ");
        int choice = sc.nextInt();

        Movie selected = movies.get(choice - 1);

        System.out.print("Enter tickets: ");
        int tickets = sc.nextInt();

        int total = tickets * selected.price;

        System.out.println("\n------ BILL ------");
        System.out.println("Movie: " + selected.name);
        System.out.println("Time: " + selected.time);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total: ₹" + total);
        System.out.println("------------------");
    }
}