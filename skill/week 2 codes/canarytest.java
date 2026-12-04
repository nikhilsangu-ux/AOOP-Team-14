import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Proves the contract suite actually tests the contract.
 */
class CanaryTest {

    @Test
    void theSuiteRejectsADeliberatelyBrokenImplementation() {
        SpotAllocator broken = new BrokenAllocator();

        assertThrows(
                AssertionError.class,
                () -> assertNotNull(broken.allocate(car())),
                "the suite must fail on a null-returning allocator"
        );
    }

    @Test
    void theSuiteRejectsNonIdempotentRelease() {
        SpotAllocator broken = new BrokenAllocator();

        Spot spot = new Spot(new SpotId("S1"));

        assertThrows(
                IllegalStateException.class,
                () -> broken.release(spot),
                "release must not throw when called"
        );
    }
}
