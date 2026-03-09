package org.example;

import org.example.database.DatabaseManager;
import org.example.scraper.MatchScraper;

public class Main {

    public static void main(String[] args) {

        System.out.println("Starting application...");

        DatabaseManager.initializeDatabase();

        System.out.println("Database ready.");

        MatchScraper.scrapeMatches();
    }
}