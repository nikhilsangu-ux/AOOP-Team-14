package waypoint.allocation;

import waypoint.model.*;

/**
 * THE CANARY.
 * Deliberately violates the SpotAllocator contract.
 *
 * CanaryTest asserts that the shared suite rejects this class.
 * If it ever passes, the contract test has stopped testing the contract.
 */
public final class BrokenAllocator implements SpotAllocator {

    @Override
    public Spot allocate(Vehicle v) {
        return null;
    }

    @Override
    public void release(Spot s) {
        throw new IllegalStateException();
    }
}
