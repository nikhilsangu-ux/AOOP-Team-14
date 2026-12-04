package waypoint.model;

/**
 * Represents the different types of parking spots.
 */
public sealed interface SpotType
        permits SpotType.Compact, SpotType.Large, SpotType.Ev {

    record Compact() implements SpotType {}

    record Large() implements SpotType {}

    record Ev(int kw) implements SpotType {}

    static boolean fits(VehicleSize size, SpotType spot) {
        return switch (spot) {
            case Compact c -> size == VehicleSize.COMPACT;
            case Large l -> true;
            case Ev e -> size == VehicleSize.EV;
        };
    }
}
