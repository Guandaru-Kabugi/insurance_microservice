package com.insurance.member.repository;

import com.insurance.member.model.Dependant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface DependantRepository extends JpaRepository<Dependant, Long> {

    @Query(value = "SELECT * FROM dependants WHERE id = :id AND member_id = :memberId", nativeQuery = true)
    Optional<Dependant> findByIdAndMemberId(@Param("id") Long id, @Param("memberId") Long memberId);


}
