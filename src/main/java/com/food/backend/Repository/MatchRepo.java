package com.food.backend.Repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.food.backend.Entity.Match;

@Repository
public interface MatchRepo extends JpaRepository<Match, UUID> {
    @Query("select distinct m from Match m join m.orgs o where o.phone = :phone")
    Optional<Match> findByOrgPhone(@Param("phone") Long phone);

}
