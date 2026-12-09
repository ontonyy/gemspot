package ee.gemspot.api.repository;

import ee.gemspot.api.domain.*;
import ee.gemspot.api.dto.EventCountDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, String> {
    long countByName(String name);

    @Query("select new ee.gemspot.api.dto.EventCountDto(e.name, count(e)) "
            + "from Event e group by e.name order by count(e) desc")
    List<EventCountDto> countsGroupedByName();
}
