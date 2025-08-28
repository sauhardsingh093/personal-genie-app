package com.mygenie.personalgenie.repository;

import com.mygenie.personalgenie.model.EasyButton;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface EasyButtonRepository extends CrudRepository<EasyButton,Long> {
    @Query("SELECT button_event from easy_buttons where feeling_name =:feeling")
    public List<String> findEasyButtonsByFeeling(@Param("feeling") String feeling);
}
