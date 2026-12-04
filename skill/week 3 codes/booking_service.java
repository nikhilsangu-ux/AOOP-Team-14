package waypoint.domain;

import java.time.Clock;
import java.time.Instant;

public class BookingService {

    private final SpotAllocator allocator;
    private final Clock clock;
    private final FarePolicy farePolicy;
    private final PaymentGateway paymentGateway;
    private final TicketRepository ticketRepository;
    private final EventPublisher eventPublisher;

    public BookingService(
            SpotAllocator allocator,
            Clock clock,
            FarePolicy farePolicy,
            PaymentGateway paymentGateway,
            TicketRepository ticketRepository,
            EventPublisher eventPublisher) {

        this.allocator = allocator;
        this.clock = clock;
        this.farePolicy = farePolicy;
        this.paymentGateway = paymentGateway;
        this.ticketRepository = ticketRepository;
        this.eventPublisher = eventPublisher;
    }

    public Ticket book(Vehicle v) {

        Spot s = allocator.allocate(v);

        Ticket t = new Ticket(
                TicketId.next(),
                s.id(),
                Instant.now(clock)
        );

        double amt = farePolicy.calculate(v.type(), t);

        paymentGateway.charge(v.ownerId(), amt);

        ticketRepository.save(t);

        eventPublisher.publish(
                new VehicleParkedEvent(v, s, t)
        );

        return t;
    }
}
