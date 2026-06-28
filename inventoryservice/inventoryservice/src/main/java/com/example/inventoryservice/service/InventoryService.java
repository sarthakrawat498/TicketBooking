package com.example.inventoryservice.service;

import com.example.inventoryservice.dto.response.EventInventoryResponse;
import com.example.inventoryservice.dto.response.VenueInventoryResponse;
import com.example.inventoryservice.entity.Event;
import com.example.inventoryservice.entity.Venue;
import com.example.inventoryservice.repository.EventRepository;
import com.example.inventoryservice.repository.VenueRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
@Slf4j
public class InventoryService {
    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    public List<EventInventoryResponse> getAllEvents(){
        final List<Event> events = eventRepository.findAll();
        return events.stream()
                .map(event -> EventInventoryResponse.builder()
                        .event(event.getName())
                        .capacity(event.getLeftCapacity())
                        .venue(event.getVenue())
                        .build())
                .collect(Collectors.toList());
    }

    public VenueInventoryResponse getVenueInformation(Long venueId) {
        Venue venue = venueRepository.findById(venueId).orElse(null);
        return VenueInventoryResponse.builder()
                .venueId(venue.getId())
                .venueName(venue.getName())
                .totalCapacity(venue.getTotalCapacity())
                .build();
    }


    public EventInventoryResponse getEventInventory(Long eventId) {
        Event event = eventRepository.findById(eventId).orElse(null);
        return EventInventoryResponse.builder()
                .event(event.getName())
                .eventId(event.getId())
                .ticketPrice(event.getTicketPrice())
                .venue(event.getVenue())
                .capacity(event.getLeftCapacity())
                .build();
    }

    @Transactional
    public void updateEventCapacity(Long eventId, Long ticketsBooked) {
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new RuntimeException("Event not found"));
        Long leftCapacity = event.getLeftCapacity();
        if (ticketsBooked > leftCapacity){
            throw new RuntimeException("Not enough tickets available");
        }else {
            event.setLeftCapacity(leftCapacity-ticketsBooked);
        }
        eventRepository.saveAndFlush(event);
        log.info("Updated event capacity for event id : {} with tickets booked : {}" ,eventId, ticketsBooked );
    }
}
