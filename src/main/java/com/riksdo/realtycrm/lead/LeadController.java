package com.riksdo.realtycrm.lead;

import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController @RequestMapping("/api/leads")
public class LeadController {
    private final LeadRepository repository;
    public LeadController(LeadRepository repository){this.repository=repository;}
    @GetMapping public List<Lead> all(){return repository.findAll();}
    @GetMapping("/due") public List<Lead> due(@RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date){return repository.findByNextFollowUpLessThanEqualOrderByNextFollowUpAsc(date);}
    @PostMapping @ResponseStatus(HttpStatus.CREATED) public Lead create(@Valid @RequestBody Lead lead){lead.setId(null); return repository.save(lead);}
    @PutMapping("/{id}") public Lead update(@PathVariable Long id,@Valid @RequestBody Lead input){
        Lead l=repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));
        l.setCustomerName(input.getCustomerName()); l.setPhone(input.getPhone()); l.setPreferredLocation(input.getPreferredLocation());
        l.setPropertyType(input.getPropertyType()); l.setBudget(input.getBudget()); l.setPurpose(input.getPurpose());
        l.setStatus(input.getStatus()); l.setNextFollowUp(input.getNextFollowUp()); l.setNotes(input.getNotes()); l.setConsentToWhatsapp(input.isConsentToWhatsapp());
        return repository.save(l);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repository.deleteById(id);}
    @GetMapping("/summary") public Map<String,Long> summary(){
        List<Lead> all=repository.findAll();
        return Map.of("total",(long)all.size(),"new",count(all,"NEW"),"interested",count(all,"INTERESTED"),"siteVisits",count(all,"SITE_VISIT"),"closed",count(all,"CLOSED"));
    }
    private long count(List<Lead> leads,String status){return leads.stream().filter(l->status.equals(l.getStatus())).count();}
}
