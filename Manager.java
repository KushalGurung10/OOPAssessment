package assessment_quiz;

import java.util.*;

/**
 * Produces reports using CompetitorList.
 */
public class Manager {

    private CompetitorList competitorList;

    public Manager() {
        competitorList = new CompetitorList();
    }

    public List<Competitor> getCompetitorTable() {
        return competitorList.getAllCompetitors();
    }

    public Competitor getTopPerformer() {
        return competitorList.getTopPerformer();
    }

    public String getStatisticsReport() {

        Map<Integer, Integer> freq = competitorList.scoreFrequency();
        StringBuilder sb = new StringBuilder();

        sb.append("Statistical Summary\n");
        sb.append("-------------------\n");
        sb.append("Total number of competitors: ")
          .append(competitorList.getAllCompetitors().size())
          .append("\n\n");

        sb.append("Frequency of individual scores:\n");
        sb.append("Score:\t");

        for (int s : freq.keySet()) sb.append(s).append("\t");
        sb.append("\nFreq:\t");

        for (int v : freq.values()) sb.append(v).append("\t");

        return sb.toString();
    }
}
