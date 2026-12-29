package Course;

import java.util.Objects;

public class Course {

	public String title;
    public int obstacleCount;

    public Course(String title, int obstacleCount) {
        this.title = title;
        this.obstacleCount = obstacleCount;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Course)) return false;
        Course c = (Course) o;
        return Objects.equals(this.title, c.title)
                && this.obstacleCount == c.obstacleCount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, obstacleCount);
    }
	
}
