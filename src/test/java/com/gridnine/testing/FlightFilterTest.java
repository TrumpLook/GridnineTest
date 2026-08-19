package com.gridnine.testing;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FlightFilterTest {
    private static final LocalDateTime NOW = LocalDateTime.of(2026, 8, 19, 12, 0);

    @Test
    void excludesFlightsWithDepartureBeforeCurrentTime() {
        DepartureBeforeNowRule rule = new DepartureBeforeNowRule(() -> NOW);

        assertTrue(rule.shouldExclude(flight(segment(NOW.minusMinutes(1), NOW.plusHours(1)))));
        assertFalse(rule.shouldExclude(flight(segment(NOW.plusMinutes(1), NOW.plusHours(1)))));
    }

    @Test
    void excludesFlightsWithArrivalBeforeDeparture() {
        ArrivalBeforeDepartureRule rule = new ArrivalBeforeDepartureRule();

        assertTrue(rule.shouldExclude(flight(segment(NOW, NOW.minusHours(1)))));
        assertFalse(rule.shouldExclude(flight(segment(NOW, NOW.plusHours(1)))));
    }

    @Test
    void excludesFlightsWithTotalGroundTimeGreaterThanLimit() {
        GroundTimeExceedsRule rule = new GroundTimeExceedsRule(Duration.ofHours(2));

        assertTrue(rule.shouldExclude(flight(
                segment(NOW, NOW.plusHours(1)),
                segment(NOW.plusHours(4), NOW.plusHours(5)))));
        assertFalse(rule.shouldExclude(flight(
                segment(NOW, NOW.plusHours(1)),
                segment(NOW.plusHours(3), NOW.plusHours(4)))));
    }

    @Test
    void keepsOnlyFlightsThatDoNotMatchRule() {
        Flight validFlight = flight(segment(NOW.plusHours(1), NOW.plusHours(2)));
        Flight invalidFlight = flight(segment(NOW.minusHours(1), NOW.plusHours(2)));
        FlightFilter filter = new FlightFilter();

        List<Flight> result = filter.excludeByRule(
                List.of(validFlight, invalidFlight),
                new DepartureBeforeNowRule(() -> NOW));

        assertEquals(List.of(validFlight), result);
    }

    private static Flight flight(Segment... segments) {
        return new Flight(List.of(segments));
    }

    private static Segment segment(LocalDateTime departure, LocalDateTime arrival) {
        return new Segment(departure, arrival);
    }
}