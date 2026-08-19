package com.gridnine.testing;

import java.time.Duration;
import java.util.List;

class GroundTimeExceedsRule implements FlightFilterRule {
    private final Duration maxGroundTime;

    GroundTimeExceedsRule(Duration maxGroundTime) {
        this.maxGroundTime = maxGroundTime;
    }

    @Override
    public boolean shouldExclude(Flight flight) {
        List<Segment> segments = flight.getSegments();
        Duration groundTime = Duration.ZERO;

        for (int i = 1; i < segments.size(); i++) {
            Segment previous = segments.get(i - 1);
            Segment current = segments.get(i);
            groundTime = groundTime.plus(Duration.between(
                    previous.getArrivalDate(),
                    current.getDepartureDate()));
        }

        return groundTime.compareTo(maxGroundTime) > 0;
    }
}
