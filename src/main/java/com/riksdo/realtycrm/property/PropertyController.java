package com.riksdo.realtycrm.property;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import java.util.List;
@RestController @RequestMapping("/api/properties")
public class PropertyController {
 private final PropertyRepository repo; public PropertyController(PropertyRepository repo){this.repo=repo;}
 @GetMapping public List<Property> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Property create(@Valid @RequestBody Property p){p.setId(null);return repo.save(p);}
 @PutMapping("/{id}") public Property update(@PathVariable Long id,@RequestBody Property p){Property old=repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));old.setTitle(p.getTitle());old.setLocation(p.getLocation());old.setPropertyType(p.getPropertyType());old.setConfiguration(p.getConfiguration());old.setPrice(p.getPrice());old.setAvailability(p.getAvailability());old.setDescription(p.getDescription());return repo.save(old);}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
