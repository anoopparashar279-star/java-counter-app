import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CounterTest {

    @Test
    public void testIncrement() {

        Counter counter = new Counter();

        counter.increment();

        assertEquals(1, counter.getCount());
    }

    @Test
    public void testDecrement() {

        Counter counter = new Counter();

        counter.decrement();

        assertEquals(-1, counter.getCount());
    }

    @Test
    public void testReset() {

        Counter counter = new Counter();

        counter.increment();
        counter.increment();

        counter.reset();

        assertEquals(0, counter.getCount());
    }

    @Test
    public void testMultipleIncrements() {

        Counter counter = new Counter();

        counter.increment();
        counter.increment();
        counter.increment();

        assertEquals(3, counter.getCount());
    }
}
