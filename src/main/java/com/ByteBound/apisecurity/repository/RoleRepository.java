package com.ByteBound.apisecurity.repository;

import com.fasterxml.jackson.databind.ser.std.StdArraySerializers;
import com.ByteBound.apisecurity.model.ERole;
import com.ByteBound.apisecurity.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByErole(ERole erole);
    Boolean existsByErole(ERole erole);
}
