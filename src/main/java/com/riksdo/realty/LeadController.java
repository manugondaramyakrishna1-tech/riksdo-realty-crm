package com.riksdo.realty;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.*;
@RestController @RequestMapping("/api/leads") @CrossOrigin
public class LeadController {
 private final LeadRepository repo;
 public LeadController(LeadRepository repo){this.repo=repo;}
 @GetMapping public List<Lead> all(){return repo.findAll();}
 @GetMapping("/{id}") public Lead one(@PathVariable Long id){return repo.findById(id).orElseThrow();}
 @PostMapping public Lead create(@Valid @RequestBody Lead lead){return repo.save(lead);}
 @PutMapping("/{id}") public Lead update(@PathVariable Long id,@Valid @RequestBody Lead input){
  Lead l=repo.findById(id).orElseThrow(); l.setCustomerName(input.getCustomerName()); l.setPhone(input.getPhone()); l.setPreferredLocation(input.getPreferredLocation()); l.setPropertyType(input.getPropertyType()); l.setBudget(input.getBudget()); l.setPurpose(input.getPurpose()); l.setStatus(input.getStatus()); l.setNextFollowUp(input.getNextFollowUp()); l.setNotes(input.getNotes()); l.setWhatsappConsent(input.isWhatsappConsent()); return repo.save(l);
 }
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
 @GetMapping("/due") public List<Lead> due(){return repo.findByNextFollowUpLessThanEqualOrderByNextFollowUpAsc(LocalDate.now());}
 @GetMapping("/summary") public Map<String,Long> summary(){return Map.of("total",repo.count(),"new",repo.countByStatus("NEW"),"interested",repo.countByStatus("INTERESTED"),"won",repo.countByStatus("WON"),"lost",repo.countByStatus("LOST"));}
}