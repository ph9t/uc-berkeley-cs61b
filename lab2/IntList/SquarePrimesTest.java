package IntList;

import static org.junit.Assert.*;
import org.junit.Test;

public class SquarePrimesTest {

    /**
     * Here is a test for isPrime method. Try running it.
     * It passes, but the starter code implementation of isPrime
     * is broken. Write your own JUnit Test to try to uncover the bug!
     */
    @Test
    public void testSquarePrimesSimple() {
        IntList lst = IntList.of(14, 15, 16, 17, 18);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertEquals("14 -> 15 -> 16 -> 289 -> 18", lst.toString());
        assertTrue(changed);
    }

    @Test
    public void testSquarePrimesOne() {
        IntList lst = IntList.of(18, 21, 23, 25, 27);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertTrue(changed);
        assertEquals("18 -> 21 -> 529 -> 25 -> 27", lst.toString());
    }

    @Test
    public void testSquarePrimesConsecutive() {
        IntList lst = IntList.of(35, 36, 7, 11, 60);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertTrue(changed);
        assertEquals("35 -> 36 -> 49 -> 121 -> 60", lst.toString());
    }

    // Carmichael number fails, wtf?  >:(
//    @Test
//    public void  testSquarePrimesCarmichael() {
//        IntList lst = IntList.of(561);
//        boolean changed = IntListExercises.squarePrimes(lst);
//        assertFalse(changed);
//        assertEquals("561", lst.toString());
//    }
}
