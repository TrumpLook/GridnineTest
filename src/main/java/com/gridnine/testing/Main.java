package com.gridnine.testing;

import java.time.Duration;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Flight> flights = FlightBuilder.createFlights();
        FlightFilter flightFilter = new FlightFilter();

        printFlights("All flights", flights);
        printFlights("Flights without departures before now",
                flightFilter.excludeByRule(flights, new DepartureBeforeNowRule()));
        printFlights("Flights without segments arriving before departure",
                flightFilter.excludeByRule(flights, new ArrivalBeforeDepartureRule()));
        printFlights("Flights with total ground time not exceeding two hours",
                flightFilter.excludeByRule(flights,
                        new GroundTimeExceedsRule(Duration.ofHours(2))));
    }

    private static void printFlights(String title, List<Flight> flights) {
        System.out.println(title + ":");
        flights.forEach(System.out::println);
        System.out.println();
    }
}
