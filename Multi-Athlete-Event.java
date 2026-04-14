import java.util.*;

// ─────────────────────────────────────────────────────────────
//  BASE CLASS
// ─────────────────────────────────────────────────────────────
class Athlete {
    String name;
    int    age;
    String sport;

    public Athlete(String name, int age, String sport) {
        this.name  = name;
        this.age   = age;
        this.sport = sport;
    }
}

// ─────────────────────────────────────────────────────────────
//  INTERFACE – Abstraction / Reward Logic
// ─────────────────────────────────────────────────────────────
interface Rewardable {
    void giveReward();
}

// ─────────────────────────────────────────────────────────────
//  1. TeamRoster – stores multiple Athlete objects
// ─────────────────────────────────────────────────────────────
class TeamRoster {
    private List<Athlete> roster;

    public TeamRoster() {
        this.roster = new ArrayList<>();
    }

    /** Add an athlete to the roster. */
    public void addAthlete(Athlete a) {
        roster.add(a);
    }

    /** Return the list of all athletes. */
    public List<Athlete> getAthletes() {
        return roster;
    }
}

// ─────────────────────────────────────────────────────────────
//  2. AthleteViewer – display helpers
// ─────────────────────────────────────────────────────────────
class AthleteViewer {
    private List<Athlete> athletes;

    public AthleteViewer(List<Athlete> athletes) {
        this.athletes = athletes;
    }

    /** Print every athlete in the roster. */
    public void displayAll() {
        System.out.println("\n========== All Athletes ==========");
        for (Athlete a : athletes) {
            System.out.printf("  %-10s | Age: %d | Sport: %s%n",
                    a.name, a.age, a.sport);
        }
        System.out.println("==================================");
    }

    /** Filter and display athletes by sport. */
    public void displayBySport(String sport) {
        System.out.println("\n--- Athletes in " + sport + " ---");
        boolean found = false;
        for (Athlete a : athletes) {
            if (a.sport.equalsIgnoreCase(sport)) {
                System.out.printf("  %s (Age %d)%n", a.name, a.age);
                found = true;
            }
        }
        if (!found) System.out.println("  No athletes found for sport: " + sport);
    }
}

// ─────────────────────────────────────────────────────────────
//  3. PerformanceTracker – wraps 2D score array
// ─────────────────────────────────────────────────────────────
class PerformanceTracker {
    private int[][] scores;

    /**
     * @param scores 2-D array where each row = one athlete's event scores.
     * @throws IllegalArgumentException if any score is negative.
     */
    public PerformanceTracker(int[][] scores) {
        // Exception Handling: reject negative scores
        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++) {
                if (scores[i][j] < 0) {
                    throw new IllegalArgumentException(
                        "Invalid score at athlete[" + i + "] event[" + j +
                        "]: scores cannot be negative.");
                }
            }
        }
        this.scores = scores;
    }

    /** Sum of all scores for the athlete at the given index. */
    public int getTotalScore(int index) {
        int total = 0;
        for (int s : scores[index]) total += s;
        return total;
    }

    /** Mean score for the athlete at the given index. */
    public double getAverageScore(int index) {
        return (double) getTotalScore(index) / scores[index].length;
    }

    /** Expose the raw scores for a particular athlete (used by QualificationCheck). */
    public int[] getScoresForAthlete(int index) {
        return scores[index];
    }
}

// ─────────────────────────────────────────────────────────────
//  4. QualificationCheck – validates scores + age
// ─────────────────────────────────────────────────────────────
class QualificationCheck {

    /**
     * Rules:
     *   • Any individual score below cutoff  → NOT qualified
     *   • Average score below cutoff          → NOT qualified
     *   • Age below 18                        → NOT qualified
     */
    public boolean isQualified(int[] scores, int cutoff, int age) {
        if (age < 18) return false;

        int total = 0;
        for (int s : scores) {
            if (s < cutoff) return false;
            total += s;
        }

        double avg = (double) total / scores.length;
        return !(avg < cutoff);
    }
}

// ─────────────────────────────────────────────────────────────
//  5. SportDesk – available sports & participant caps
// ─────────────────────────────────────────────────────────────
class SportDesk {
    private Map<String, Integer> sportMap;   // sport → max participants
    private Map<String, Integer> registered; // sport → current count

    public SportDesk() {
        this.sportMap   = new HashMap<>();
        this.registered = new HashMap<>();
    }

    /** Register a sport with a maximum participant limit. */
    public void addSport(String sport, int maxParticipants) {
        sportMap.put(sport, maxParticipants);
        registered.put(sport, 0);
    }

    /**
     * Returns true if there is still capacity in the sport.
     * Prints "Invalid sport" if sport is not found.
     */
    public boolean checkAvailability(String sport) {
        if (!sportMap.containsKey(sport)) {
            System.out.println("  ⚠  Invalid sport: " + sport);
            return false;
        }
        int max     = sportMap.get(sport);
        int current = registered.get(sport);
        return current < max;
    }

    /**
     * Register one participant for a sport.
     * Returns false if sport is full or not found.
     */
    public boolean registerParticipant(String sport) {
        if (!checkAvailability(sport)) return false;
        registered.put(sport, registered.get(sport) + 1);
        return true;
    }

    /** Print current capacity status for all sports. */
    public void displayCapacityStatus() {
        System.out.println("\n--- Sport Desk Capacity ---");
        for (String sport : sportMap.keySet()) {
            int max  = sportMap.get(sport);
            int used = registered.get(sport);
            System.out.printf("  %-12s : %d / %d slots used%n", sport, used, max);
        }
    }
}

// ─────────────────────────────────────────────────────────────
//  6. EventReport – formatted per-athlete report
// ─────────────────────────────────────────────────────────────
class EventReport {

    /** Print the formatted report for one athlete. */
    public void printReport(Athlete a, int total, double avg, boolean qualified) {
        System.out.println("\n┌─────────────────────────────┐");
        System.out.printf( "│  Athlete     : %-13s │%n", a.name);
        System.out.printf( "│  Sport       : %-13s │%n", a.sport);
        System.out.printf( "│  Age         : %-13d │%n", a.age);
        System.out.printf( "│  Total Score : %-13d │%n", total);
        System.out.printf( "│  Avg Score   : %-13.2f │%n", avg);
        System.out.printf( "│  Qualified   : %-13s │%n", qualified ? "✅ YES" : "❌ NO");
        System.out.println("└─────────────────────────────┘");
    }
}

// ─────────────────────────────────────────────────────────────
//  Qualified athlete – implements Rewardable
// ─────────────────────────────────────────────────────────────
class QualifiedAthlete extends Athlete implements Rewardable {

    public QualifiedAthlete(String name, int age, String sport) {
        super(name, age, sport);
    }

    @Override
    public void giveReward() {
        System.out.println("  🏅  Reward: Congratulations, " + this.name +
                           "! You qualified and earned a reward!");
    }
}

// ─────────────────────────────────────────────────────────────
//  BONUS – Sorter by total score (descending)
// ─────────────────────────────────────────────────────────────
class AthleteSorter {

    /**
     * Bubble-sort athletes (and parallel score array) by total score descending.
     * Returns a new sorted copy; original lists are untouched.
     */
    public static void sortByTotalDescending(List<Athlete> athletes,
                                              int[] totals) {
        int n = athletes.size();
        // Work on index arrays to keep pairing intact
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) indices[i] = i;

        Arrays.sort(indices, (a, b) -> totals[b] - totals[a]);

        System.out.println("\n🏆  Ranking by Total Score (highest → lowest):");
        System.out.println("   Rank | Athlete    | Sport       | Total");
        System.out.println("   -----|------------|-------------|------");
        for (int rank = 0; rank < n; rank++) {
            int i = indices[rank];
            System.out.printf("   %4d | %-10s | %-11s | %d%n",
                    rank + 1, athletes.get(i).name,
                    athletes.get(i).sport, totals[i]);
        }

        System.out.println("\n🥇  Top Performer: " + athletes.get(indices[0]).name +
                           " with total score " + totals[indices[0]]);
    }
}

// ─────────────────────────────────────────────────────────────
//  MAIN
// ─────────────────────────────────────────────────────────────
public class AthleteEventManagement {

    public static void main(String[] args) {

        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║  MULTI-ATHLETE EVENT MANAGEMENT SYS  ║");
        System.out.println("╚══════════════════════════════════════╝");

        // ── 1. Create athletes and add to TeamRoster ──────────────
        TeamRoster roster = new TeamRoster();
        roster.addAthlete(new Athlete("Sam",  22, "Swimming"));
        roster.addAthlete(new Athlete("Leo",  25, "Athletics"));
        roster.addAthlete(new Athlete("Nina", 19, "Swimming"));
        roster.addAthlete(new Athlete("Jay",  16, "Athletics")); // age < 18 → fails
        roster.addAthlete(new Athlete("Mia",  21, "Cycling"));   // unknown sport

        List<Athlete> athletes = roster.getAthletes();

        // ── 2. Display athletes ───────────────────────────────────
        AthleteViewer viewer = new AthleteViewer(athletes);
        viewer.displayAll();
        viewer.displayBySport("Swimming");
        viewer.displayBySport("Archery");   // not in roster

        // ── 3. Scores (one row per athlete, matching roster order) ─
        int[][] rawScores = {
            {88, 76, 91},   // Sam
            {70, 60, 65},   // Leo
            {95, 90, 93},   // Nina
            {80, 82, 78},   // Jay  (fails age check)
            {72, 68, 74}    // Mia  (fails cutoff check)
        };

        PerformanceTracker tracker;
        try {
            tracker = new PerformanceTracker(rawScores);
        } catch (IllegalArgumentException e) {
            System.out.println("Score Error: " + e.getMessage());
            return;
        }

        // ── 4. Sport desk ─────────────────────────────────────────
        SportDesk desk = new SportDesk();
        desk.addSport("Swimming",  2);
        desk.addSport("Athletics", 1);

        // ── 5. Qualification check, report, and rewards ───────────
        QualificationCheck checker = new QualificationCheck();
        EventReport        report  = new EventReport();

        int    cutoff = 75;
        int[]  totals = new int[athletes.size()];

        System.out.println("\n\n===== EVENT REPORTS =====");

        for (int i = 0; i < athletes.size(); i++) {
            Athlete a    = athletes.get(i);
            int[]   sc   = tracker.getScoresForAthlete(i);
            int     tot  = tracker.getTotalScore(i);
            double  avg  = tracker.getAverageScore(i);
            totals[i]    = tot;

            boolean qualified = checker.isQualified(sc, cutoff, a.age);

            // Validate sport availability
            boolean sportAvailable = desk.checkAvailability(a.sport);
            if (!sportAvailable && !a.sport.equals("Cycling")) {
                // "Cycling" simply not registered; handled by "Invalid sport" message
            }

            // Register the athlete if they qualify and sport has capacity
            if (qualified) {
                boolean registered = desk.registerParticipant(a.sport);
                if (!registered) {
                    qualified = false; // no slot → disqualify
                    System.out.println("  ℹ  " + a.name +
                            ": sport full, overriding qualification to NO.");
                }
            }

            report.printReport(a, tot, avg, qualified);

            // Give reward via Rewardable interface
            if (qualified) {
                QualifiedAthlete qa = new QualifiedAthlete(a.name, a.age, a.sport);
                qa.giveReward();
            }
        }

        // ── 6. Sport desk capacity summary ───────────────────────
        desk.displayCapacityStatus();

        // ── BONUS: Sort & show top performer ──────────────────────
        AthleteSorter.sortByTotalDescending(athletes, totals);

        // ── Demonstrate exception handling with a bad score ───────
        System.out.println("\n--- Exception Handling Demo ---");
        try {
            int[][] badScores = {{88, -5, 91}};
            new PerformanceTracker(badScores);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✔  Caught expected error: " + e.getMessage());
        }

        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║          END OF EVENT REPORT          ║");
        System.out.println("╚══════════════════════════════════════╝");
    }
}
