package org.example.models;

public class Match {
    private final String homeTeam;
    private final String awayTeam;
    private final String matchDate;
    private final String competition;

    public Match(String homeTeam, String awayTeam, String matchDate, String competition) {
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.matchDate = matchDate;
        this.competition = competition;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public String getCompetition() {
        return competition;
    }

    @Override
    public String toString() {
        return matchDate + " | " + competition + " | " + homeTeam + " vs " + awayTeam;
    }
}