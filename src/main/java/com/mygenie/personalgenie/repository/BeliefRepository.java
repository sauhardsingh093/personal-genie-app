
// src/main/java/com/mygenie/personalgenie/repository/BeliefRepository.java
package com.mygenie.personalgenie.repository;

import com.mygenie.personalgenie.model.Belief;
import org.springframework.data.repository.CrudRepository; // Spring Data's CrudRepository
import org.springframework.data.jdbc.repository.query.Query; // For custom queries

import java.util.List;

/**
 * Spring Data JDBC Repository for the Belief entity.
 * By extending CrudRepository, Spring Data JDBC automatically provides:
 * - save(S entity): Saves a given entity.
 * - findById(ID id): Returns the entity for the given ID.
 * - findAll(): Returns all entities.
 * - count(): Returns the number of entities.
 * - delete(T entity): Deletes the given entity.
 * - existsById(ID id): Returns whether an entity with the given ID exists.
 *
 * The first generic parameter is your Entity type (Belief).
 * The second generic parameter is the type of your @Id field (Long).
 */
public interface BeliefRepository extends CrudRepository<Belief, Long> {

    /**
     * Custom query to find all beliefs where empowering_belief is not null and not empty.
     * Uses @Query to define the native SQL.
     * :emptyString is a named parameter that will be replaced by the method argument.
     * @param emptyString An empty string to check against.
     * @return A list of matching Belief objects.
     */
    @Query("SELECT id, limiting_belief, empowering_belief FROM belief WHERE empowering_belief IS NOT NULL AND empowering_belief <> :emptyString")
    List<Belief> findByEmpoweringBeliefIsNotNullAndEmpoweringBeliefIsNot(String emptyString);

    /**
     * Custom query to find all beliefs where limiting_belief is not null and not empty.
     * Custom query to find all beliefs where limiting_belief is not null and not empty.
     * Uses @Query to define the native SQL.
     * @param emptyString An empty string to check against.
     * @return A list of matching Belief objects.
     */
    @Query("SELECT id, limiting_belief, empowering_belief FROM belief WHERE limiting_belief IS NOT NULL AND limiting_belief <> :emptyString")
    List<Belief> findByLimitingBeliefIsNotNullAndLimitingBeliefIsNot(String emptyString);
}

