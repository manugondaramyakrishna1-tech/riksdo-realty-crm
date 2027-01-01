package com.riksdo.realtycrm.property;
import jakarta.persistence.*;
@Entity @Table(name="properties")
public class Property {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title; private String location; private String propertyType; private String configuration; private String price; private String availability="AVAILABLE"; private String description;
 public Long getId(){return id;} public void setId(Long v){id=v;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public String getLocation(){return location;} public void setLocation(String v){location=v;} public String getPropertyType(){return propertyType;} public void setPropertyType(String v){propertyType=v;} public String getConfiguration(){return configuration;} public void setConfiguration(String v){configuration=v;} public String getPrice(){return price;} public void setPrice(String v){price=v;} public String getAvailability(){return availability;} public void setAvailability(String v){availability=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;}
}
