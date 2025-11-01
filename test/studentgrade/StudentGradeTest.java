package studentgrade;

import org.junit.Test;
import static org.junit.Assert.*;

public class StudentGradeTest {

    @Test
    public void testGradeA() {
        String result = StudentGrade.getGrade(95);
        assertEquals("A", result);
    }

    @Test
    public void testGradeB() {
        String result = StudentGrade.getGrade(85);
        assertEquals("B", result);
    }


    @Test
    public void testGradeF() {
        String result = StudentGrade.getGrade(60);
        assertEquals("F", result);
    }
}
