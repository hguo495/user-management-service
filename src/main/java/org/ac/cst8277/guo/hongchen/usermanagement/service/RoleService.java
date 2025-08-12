package org.ac.cst8277.guo.hongchen.usermanagement.service;

import org.ac.cst8277.guo.hongchen.usermanagement.entity.Role;
import org.ac.cst8277.guo.hongchen.usermanagement.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleService {
    
    @Autowired
    private RoleRepository roleRepository;
    
    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }
}
