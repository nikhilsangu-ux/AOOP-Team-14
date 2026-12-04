package waypoint;

import waypoint.domain.BookingService;
import waypoint.domain.ports.*;
import waypoint.infra.jdbc.MySqlTicketStore;
import waypoint.infra.payments.RazorpayClient;
import waypoint.infra.notify.SmsSender;

import java.time.Clock;

public final class CompositionRoot {

    public static void main(String[] args) {

        Clock clock = Clock.systemDefaultZone();

        SpotAllocator allocator = new NearestFirstAllocator(db);

        FarePolicy farePolicy = new FareCalculator();

        PaymentGateway paymentGateway = new RazorpayClient(KEY);

        TicketRepository ticketRepository = new MySqlTicketStore();

        DomainEvents events = new SmsDomainEvents(
                new SmsSender()
        );

        BookingService bookingService = new BookingService(
                allocator,
                clock,
                farePolicy,
                paymentGateway,
                ticketRepository,
                events
        );

        startServer(bookingService);
    }
}
