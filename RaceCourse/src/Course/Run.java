package Course;

import java.util.*;

public class Run {
	public Course course;
    public boolean complete;
    public List<Integer> obstacleTimes;

    public Run(Course course) {
        this.course = course;
        this.complete = false;
        this.obstacleTimes = new ArrayList<>();
    }

    public void addObstacleTime(int time) {
        if (complete) {
            throw new IllegalStateException("Run already complete");
        }

        obstacleTimes.add(time);

        if (obstacleTimes.size() == course.obstacleCount) {
            complete = true;
        }
    }

    public int getRunTime() {
        return obstacleTimes.stream().mapToInt(Integer::intValue).sum();
    }
	

}
