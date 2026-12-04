package waypoint.domain.ports;

import waypoint.model.Spot;
import waypoint.model.Vehicle;
import waypoint.model.Ticket;
import waypoint.allocation.NoSpotAvailable;

public final class DomainPorts {

    private DomainPorts() {}

    public interface SpotAllocator {
        Spot allocate(Vehicle vehicle) throws NoSpotAvailable;
        void release(Spot spot);
    }

    public interface FarePolicy {
        double calculate(Vehicle vehicle, Ticket ticket);
    }

    public interface PaymentGateway {
        void charge(String ownerId, double amount);
    }

    public interface TicketRepository {
        void save(Ticket ticket);
    }

    public interface DomainEvents {
        void publish(Object event);
    }
}
