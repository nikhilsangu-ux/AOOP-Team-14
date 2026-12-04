package waypoint.allocation;

import waypoint.model.*;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Allocates a spot on the least-occupied level.
 * If multiple spots are available on that level,
 * selects the nearest spot to the gate.
 */
public final class LevelBalancingAllocator implements SpotAllocator {

    private final List<Spot> spots;
    private final ReentrantLock lock = new ReentrantLock();

    public LevelBalancingAllocator(List<Spot> spots) {
        this.spots = List.copyOf(spots);
    }

    @Override
    public Spot allocate(Vehicle vehicle) throws NoSpotAvailable {
        if (vehicle == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        lock.lock();
        try {
            Map<Integer, Long> occupiedCounts = spots.stream()
                    .filter(Spot::isOccupied)
                    .collect(Collectors.groupingBy(
                            Spot::level,
                            Collectors.counting()
                    ));

            return spots.stream()
                    .filter(spot -> !spot.isOccupied())
                    .min(Comparator
                            .comparingLong((Spot spot) ->
                                    occupiedCounts.getOrDefault(spot.level(), 0L))
                            .thenComparingDouble(Spot::distanceFromGate))
                    .filter(spot -> spot.tryAssign(vehicle.id()))
                    .orElseThrow(NoSpotAvailable::new);

        } finally {
            lock.unlock();
        }
    }

    @Override
    public void release(Spot spot) {
        if (spot == null) {
            throw new IllegalArgumentException("Spot cannot be null");
        }

        lock.lock();
        try {
            spot.release();
        } finally {
            lock.unlock();
        }
    }
}
