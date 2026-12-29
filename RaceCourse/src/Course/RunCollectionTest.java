package Course;

import org.junit.Test;
import static org.junit.Assert.*;

public class RunCollectionTest {
	
	  @Test
	    public void testRunCompletion() {
	        Course course = new Course("Test", 2);
	        Run run = new Run(course);

	        run.addObstacleTime(3);
	        assertFalse(run.complete);

	        run.addObstacleTime(5);
	        assertTrue(run.complete);
	        assertEquals(8, run.getRunTime());
	    }

	    @Test(expected = IllegalStateException.class)
	    public void testAddAfterComplete() {
	        Course course = new Course("Test", 1);
	        Run run = new Run(course);

	        run.addObstacleTime(5);
	        run.addObstacleTime(3); // should throw
	    }

	    @Test
	    public void testRunCollection() {
	        Course course = new Course("Test", 2);

	        Run r1 = new Run(course);
	        r1.addObstacleTime(3);
	        r1.addObstacleTime(5);

	        Run r2 = new Run(course);
	        r2.addObstacleTime(2);
	        r2.addObstacleTime(2);

	        RunCollection rc = new RunCollection(course);
	        rc.addRun(r1);
	        rc.addRun(r2);

	        assertEquals(2, rc.getNumRuns());
	        assertEquals(4, rc.personalBest());
	    }

}
