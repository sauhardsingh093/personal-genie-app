package com.mygenie.personalgenie.model;

import lombok.Data; // Assuming you have Lombok set up
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column; // Import @Column

@Data
@NoArgsConstructor
@AllArgsConstructor

public class EasyButton {
    @Id
    Long id;

    @Column("feeling_name")
    String feelingName;

    @Column("button_event")
    String buttonEvent;
}
