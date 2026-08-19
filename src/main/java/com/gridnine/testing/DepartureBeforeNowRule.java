package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.function.Supplier;

class DepartureBeforeNowRule implements FlightFilterRule {
    private final Supplier<LocalDateTime> currentTimeSupplier;

    DepartureBeforeNowRule() {
        this(LocalDateTime::now);
    }

    DepartureBeforeNowRule(Supplier<LocalDateTime> currentTimeSupplier) {
        this.currentTimeSupplier = currentTimeSupplier;
    }

    @Override
    public boolean shouldExclude(Flight flight) {
        LocalDateTime now = currentTimeSupplier.get();
        return flight.getSegments().stream()
                .anyMatch(segment -> segment.getDepartureDate().isBefore(now));
    }
}
