package com.gridnine.testing;

class ArrivalBeforeDepartureRule implements FlightFilterRule {
    @Override
    public boolean shouldExclude(Flight flight) {
        return flight.getSegments().stream()
                .anyMatch(segment -> segment.getArrivalDate()
                        .isBefore(segment.getDepartureDate()));
    }
}
