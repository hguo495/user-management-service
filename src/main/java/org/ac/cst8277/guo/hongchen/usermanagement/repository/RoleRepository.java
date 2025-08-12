package org.ac.cst8277.guo.hongchen.usermanagement.repository;

import org.ac.cst8277.guo.hongchen.usermanagement.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, byte[]> {
}
