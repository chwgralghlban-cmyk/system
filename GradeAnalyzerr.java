public class GradeAnalyzerr {


    public static String getGrade(int score) {
        if (score < 0 || score > 100) return "Invalid";
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "F";
    }


    public static double getAverage(int[] scores) {
        int sum = 0;
        for (int s : scores) {
            sum += s;
        }
        return (double) sum / scores.length;
    }

    public static int countPassed(int[] scores) {
        int count = 0;
        for (int s : scores) {
            if (s >= 60) count++;
        }
        return count;
    }
}