
package waypoint.model;

import java.util.Objects;

/**
 * ENTITY. Identity = id.
 * Invariant: a spot cannot be assigned while occupied.
 */
public final class Spot {

    private final SpotId id;
    private VehicleId occupant;

    public Spot(SpotId id) {
        this.id = Objects.requireNonNull(id, "SpotId cannot be null");
    }

    public boolean tryAssign(VehicleId v) {
        Objects.requireNonNull(v, "VehicleId cannot be null");

        if (occupant != null) {
            return false;
        }

        occupant = v;
        return true;
    }

    public void release(VehicleId v) {
        if (v != null && v.equals(occupant)) {
            occupant = null;
        }
    }

    public boolean isFree() {
        return occupant == null;
    }

    public SpotId getId() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Spot other)) {
            return false;
        }

        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
