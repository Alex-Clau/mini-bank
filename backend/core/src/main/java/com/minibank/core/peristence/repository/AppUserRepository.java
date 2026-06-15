package com.minibank.core.peristence.repository;

import com.minibank.core.peristence.entity.AppUserEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AppUserRepository extends JpaRepository<AppUserEntity, UUID> {
    @EntityGraph(attributePaths = "accounts")
    Optional<AppUserEntity> findByIdExtended(UUID id);
}
