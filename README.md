# Movie Ticket Booking System (Java)

Simple console-based Movie Ticket Booking System made with plain Java and in-memory storage.

## Features
- Basic domain classes from your class diagram
- Enums for user/seat/screen/booking states
- Pricing strategy (`IPricingStrategy`) and add-on strategy (`IAddOnPriceStrategy`)
- Simple service APIs:
  - `SearchAPI`
  - `BookingAPI`
  - `PaymentAPI`
  - `AdminAPI`
- Full demo flow in `Main`:
  - search → select show → select seats → book → payment → ticket generation

## Project Structure
- `src/movieticket/` : all Java source files
- `out/` : compiled class files

## How to Run
```bash
mkdir -p out
javac -d out src/movieticket/*.java
java -cp out movieticket.Main
```

## Notes
- No database is used (only lists/maps in memory)
- Kept intentionally simple and readable for viva explanation
- Includes minimal validations (like seat availability)
