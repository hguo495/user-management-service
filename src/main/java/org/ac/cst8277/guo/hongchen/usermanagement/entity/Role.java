package org.ac.cst8277.guo.hongchen.usermanagement.entity;

import javax.persistence.*;

@Entity
@Table(name = "roles")
public class Role {
    @Id
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private byte[] id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "description")
    private String description;
    
    // Constructors
    public Role() {}
    
    public Role(byte[] id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
    }
    
    // Getters and Setters
    public byte[] getId() { return id; }
    public void setId(byte[] id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
