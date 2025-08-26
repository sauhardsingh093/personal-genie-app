package com.mygenie.personalgenie.repository;
import com.mygenie.personalgenie.model.twoStwoCfeelingConversion;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

public interface twoStwoCfeelingConversionRepository extends CrudRepository<twoStwoCfeelingConversion, Long> {

    @Query("SELECT preferred_feeling from twoS_twoC_feelings where current_feeling= :current_feeling")
    String findPreferredFeelingByCurrentFeeling(@Param("current_feeling") String currentFeeling);

    @Modifying
    @Query("UPDATE twoS_twoC_feelings set preferred_feeling = :preferred_feeling where current_feeling = :current_feeling")
    int updatePreferredFeelingByCurrentFeeling(@Param("current_feeling") String currentFeeling, @Param("preferred_feeling") String preferredFeeling);


}
