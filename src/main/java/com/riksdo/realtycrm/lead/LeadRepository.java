package com.riksdo.realtycrm.lead;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface LeadRepository extends JpaRepository<Lead,Long> {
    List<Lead> findByNextFollowUpLessThanEqualOrderByNextFollowUpAsc(LocalDate date);
}
