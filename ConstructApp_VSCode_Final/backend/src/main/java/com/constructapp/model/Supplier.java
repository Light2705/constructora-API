
package com.constructapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "suppliers")
@JsonIgnoreProperties({ "hibernateLazyInitializer", "handler" })
public class Supplier {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String name;

    private String contact;

    public Supplier() {}
    public Supplier(String name, String contact){ this.name = name; this.contact = contact; }

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }
    public String getName(){ return name; }
    public void setName(String name){ this.name = name; }
    public String getContact(){ return contact; }
    public void setContact(String contact){ this.contact = contact; }
}
