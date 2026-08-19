package com.gridnine.testing;

import java.util.Collection;
import java.util.List;

import static java.util.stream.Collectors.toList;

class FlightFilter {
    List<Flight> excludeByRule(Collection<Flight> flights, FlightFilterRule rule) {
        return flights.stream()
                .filter(flight -> !rule.shouldExclude(flight))
                .collect(toList());
    }
}
