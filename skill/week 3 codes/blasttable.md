# Blast Radius — Before and After

| Change | Files reopened | Core files | Tests invalidated | Wiring |
|---|---:|---:|---:|---:|
| Swap payment vendor (before) | 3 | 1 | 2 | 1 |
| Swap payment vendor (after) | 2 | 0 | 0 | 1 |
| Add notification channel (before) | 3 | 1 | 2 | 1 |
| Add notification channel (after) | 2 | 0 | 0 | 1 |
| EV per-kWh billing (before) | 3 | 1 | 2 | 1 |
| EV per-kWh billing (after) | 2 | 1 | 1 | 1 |

**Seam deliberately NOT introduced:**

I deliberately did not introduce unnecessary interfaces for every small operation because it would increase complexity and create too many files. Existing interfaces such as PaymentGateway, DomainEvents and FarePolicy provide sufficient separation. This keeps the architecture simple, maintainable and loosely coupled while following the Dependency Inversion Principle.
