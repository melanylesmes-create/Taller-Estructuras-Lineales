
package arrayList;

public class Match {
     private String homeTeam;
    private String visitingTeam;
    private int homeGoals;
    private int visitingGoals;

    // Constructor
    public Match(String homeTeam, String visitingTeam, int homeGoals, int visitingGoals) {
        this.homeTeam = homeTeam;
        this.visitingTeam = visitingTeam;
        this.homeGoals = homeGoals;
        this.visitingGoals = visitingGoals;
    }

    // Getter equipo lococal
    public String getHomeTeam() {
        return homeTeam;
    }

    // Getter equipo visitante
    public String getVisitingTeam() {
        return visitingTeam;
    }

    // Gana el local
    public boolean isHomeWin() {
        return homeGoals > visitingGoals;
    }

    // Gana el visitante
    public boolean isVisitorWin() {
        return visitingGoals > homeGoals;
    }

    // Empate
    public boolean isDraw() {
        return homeGoals == visitingGoals;
    }

    // Mostrar partido
    @Override
    public String toString() {
        return homeTeam + " " + homeGoals + " - " + visitingGoals + " " + visitingTeam;
    }
}
