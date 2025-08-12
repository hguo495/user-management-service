package org.ac.cst8277.guo.hongchen.usermanagement.entity;

import javax.persistence.*;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {
    @Id
    @Column(name = "id", columnDefinition = "BINARY(16)")
    private byte[] id;
    
    @Column(name = "name")
    private String name;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "password")
    private String password;
    
    @Column(name = "created")
    private Integer created;
    
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "users_has_roles",
        joinColumns = @JoinColumn(name = "users_id"),
        inverseJoinColumns = @JoinColumn(name = "roles_id")
    )
    private Set<Role> roles;
    
    // Constructors
    public User() {}
    
    public User(byte[] id, String name, String email, String password, Integer created) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.created = created;
    }
    
    // Getters and Setters
    public byte[] getId() { return id; }
    public void setId(byte[] id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Integer getCreated() { return created; }
    public void setCreated(Integer created) { this.created = created; }
    
    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }
}
