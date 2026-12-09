package ee.gemspot.api.service;

import ee.gemspot.api.domain.Event;
import ee.gemspot.api.dto.CreateEventDto;
import ee.gemspot.api.dto.EventCountDto;
import ee.gemspot.api.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Byte-identical port of {@code events.service.ts}.
 */
@Service
public class EventsService {

    private final EventRepository eventRepo;

    public EventsService(EventRepository eventRepo) {
        this.eventRepo = eventRepo;
    }

    public void track(CreateEventDto input) {
        Event event = new Event();
        event.setName(input.name());
        event.setProps(input.props());
        event.setPlaceId(input.placeId());
        eventRepo.save(event);
    }

    /** Grouped counts for the admin dashboard, ordered by count desc. */
    public List<EventCountDto> counts() {
        return eventRepo.countsGroupedByName();
    }
}
