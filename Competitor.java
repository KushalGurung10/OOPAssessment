package assessment_quiz;

public class Competitor {

    private int id;
    private String name;
    private String level;
    private String country;
    private int age;
    private int[] scores = new int[5];

    public Competitor(int id, String name, String level, String country, int age) {
        this.id = id;
        this.name = name;
        this.level = level;
        this.country = country;
        this.age = age;
    }

    // ---------- SETTERS ----------
    public void setScores(int[] scores) {
        this.scores = scores;
    }

    // ---------- GETTERS ----------
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getLevel() {
        return level;
    }

    public String getCountry() {
        return country;
    }

    public int getAge() {
        return age;
    }

    public int[] getScores() {
        return scores;
    }

    // ---------- CALCULATIONS ----------
    public double getOverallScore() {
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        return scores.length > 0 ? total / 5.0 : 0;
    }

    // ---------- REPORT METHODS ----------
    public String getShortDetails() {
        String initials = "";
        for (String part : name.split(" ")) {
            if (!part.isEmpty()) {
                initials += part.charAt(0);
            }
        }
        return "CN " + id + " (" + initials + ") has overall score " + getOverallScore();
    }

    public String getFullDetails() {
        StringBuilder sb = new StringBuilder();
        sb.append("Competitor ID: ").append(id).append("\n");
        sb.append("Name: ").append(name).append("\n");
        sb.append("Level: ").append(level).append("\n");
        sb.append("Country: ").append(country).append("\n");
        sb.append("Age: ").append(age).append("\n");
        sb.append("Scores: ");

        for (int s : scores) {
            sb.append(s).append(" ");
        }

        sb.append("\nOverall Score: ").append(getOverallScore());
        return sb.toString();
    }
}
