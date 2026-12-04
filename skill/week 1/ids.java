
package waypoint.model;

import java.util.Objects;

public record TicketId(String value) {

    public TicketId {
        Objects.requireNonNull(value, "TicketId cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException("TicketId cannot be blank");
        }
    }
}

record SpotId(String value) {

    public SpotId {
        Objects.requireNonNull(value, "SpotId cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException("SpotId cannot be blank");
        }
    }
}
