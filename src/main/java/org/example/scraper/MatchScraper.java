package org.example.scraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.example.models.Match;
import org.example.database.DatabaseManager;

import java.util.ArrayList;
import java.util.List;

public class MatchScraper {

    private static final String URL = "https://www.tablesleague.com/spain/laliga2/";

    public static List<Match> scrapeMatches() {

        List<Match> matches = new ArrayList<>();

        try {

            System.out.println("Scraping matches from: " + URL);

            Document doc = Jsoup.connect(URL)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .header("Accept-Language", "en-US,en;q=0.9")
                    .timeout(60000)
                    .get();

            Elements tables = doc.select("table");

            for (Element table : tables) {

                Elements rows = table.select("tr");

                for (Element row : rows) {

                    Elements cols = row.select("td");

                    if (cols.size() >= 3) {

                        String date = cols.get(0).text();
                        String teams = cols.get(1).text();

                        if (teams.contains(" - ")) {

                            String[] teamParts = teams.split(" - ");

                            String homeTeam = teamParts[0];
                            String awayTeam = teamParts[1];

                            Match match = new Match(homeTeam, awayTeam, date, "Segunda Division");

                            matches.add(match);

                            DatabaseManager.insertMatch(homeTeam, awayTeam, date, "Segunda Division");

                            System.out.println("Match: " + date + " | " + homeTeam + " vs " + awayTeam);
                        }
                    }
                }
            }

            System.out.println("Total matches extracted: " + matches.size());

        } catch (Exception e) {
            e.printStackTrace();
        }

        return matches;
    }
}