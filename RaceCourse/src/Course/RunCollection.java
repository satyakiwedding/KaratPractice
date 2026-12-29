package Course;

import java.util.*;

public class RunCollection {
	
	public Course course;
    public List<Run> runs;

    public RunCollection(Course course) {
        this.course = course;
        this.runs = new ArrayList<>();
    }

    public void addRun(Run run) {
        if (!run.course.equals(course)) {
            throw new IllegalArgumentException("Course mismatch");
        }
        runs.add(run);
    }

    public int getNumRuns() {
        return runs.size();
    }

    public int personalBest() {
        return runs.stream()
                .filter(r -> r.complete)
                .mapToInt(Run::getRunTime)
                .min()
                .orElse(Integer.MAX_VALUE);
    }


}
