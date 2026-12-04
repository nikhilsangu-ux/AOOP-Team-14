package waypoint.allocation;

import waypoint.model.*;

/**
 * Defines the contract for allocating and releasing parking spots.
 *
 * allocate(...)
 *
 * PRE  : vehicle must not be null and must not already have an active
 *        allocation.
 *
 * POST : returns one available Spot assigned to the given vehicle.
 *        If no spot is available, throws NoSpotAvailable and leaves
 *        the allocation state unchanged.
 *
 * INV  : A spot can be assigned to at most one vehicle, and a vehicle
 *        can occupy at most one spot.
 *
 * Timing       : Allocation must complete within a bounded time.
 *
 * Side effects : Updates the allocation state by assigning a spot
 *                to the vehicle.
 *
 * Idempotency  : Not idempotent. Each successful call creates a new
 *                allocation.
 *
 * Threading    : Must be thread-safe. Concurrent allocations must
 *                never assign the same spot twice.
 *
 * Ordering     : Allocations follow the allocator's defined spot
 *                selection policy.
 *
 * release(...)
 *
 * PRE  : spot must not be null.
 *
 * POST : The given spot becomes available for future allocation.
 *        Releasing an already released spot has no additional effect.
 *
 * INV  : No spot is assigned to more than one vehicle.
 *
 * Timing       : Release must complete within a bounded time.
 *
 * Side effects : Removes the existing allocation and makes the spot
 *                available.
 *
 * Idempotency  : Idempotent. Releasing the same spot multiple times
 *                has the same effect as releasing it once.
 *
 * Threading    : Must be thread-safe when releases and allocations
 *                happen concurrently.
 *
 * Ordering     : Release must not invalidate other active allocations.
 */
public interface SpotAllocator {

    Spot allocate(Vehicle vehicle) throws NoSpotAvailable;

    void release(Spot spot);
}
