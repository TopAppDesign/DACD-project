package org.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;

public class DatabaseManager {

    private static final String DB_URL = "jdbc:sqlite:data.db";

    public static void initializeDatabase() {

        try (Connection conn = DriverManager.getConnection(DB_URL);
             Statement stmt = conn.createStatement()) {

            System.out.println("Connected to SQLite database.");

            String createWeatherTable = """
                    CREATE TABLE IF NOT EXISTS weather (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        city TEXT,
                        temperature REAL,
                        humidity INTEGER,
                        wind REAL,
                        timestamp TEXT
                    );
                    """;

            String createMatchesTable = """
                    CREATE TABLE IF NOT EXISTS matches (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        home_team TEXT,
                        away_team TEXT,
                        match_date TEXT,
                        competition TEXT,
                        timestamp TEXT
                    );
                    """;

            stmt.execute(createWeatherTable);
            stmt.execute(createMatchesTable);

            System.out.println("Tables created successfully.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insertMatch(String homeTeam, String awayTeam, String matchDate, String competition) {

        String sql = "INSERT INTO matches(home_team, away_team, match_date, competition, timestamp) VALUES(?,?,?,?,datetime('now'))";

        try (Connection conn = DriverManager.getConnection(DB_URL);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, homeTeam);
            pstmt.setString(2, awayTeam);
            pstmt.setString(3, matchDate);
            pstmt.setString(4, competition);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}