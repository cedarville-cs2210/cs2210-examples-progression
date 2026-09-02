package progression;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class ProgressionTest {
    @Test
    void testNextValue() {
        Progression p = new Progression();
        assertEquals(p.nextValue(), 1);
        assertEquals(p.nextValue(), 2);
    }

    @Test
    void testNextValueWithStart() {
        Progression p = new Progression(10);
        assertEquals(p.nextValue(), 10);
        assertEquals(p.nextValue(), 11);
    }

}
