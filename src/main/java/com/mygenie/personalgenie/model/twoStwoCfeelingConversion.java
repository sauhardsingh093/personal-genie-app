// src/main/java/com/mygenie.personalgenie.model/twoStwoCfeelingConversion.java
package com.mygenie.personalgenie.model;

import lombok.Data; // Assuming you have Lombok set up
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column; // Import @Column

@Data
@NoArgsConstructor
@AllArgsConstructor
public class twoStwoCfeelingConversion {

    @Id
    private Long id; // Changed from int to Long to match SERIAL in DB

    @Column("current_feeling") // Explicitly map Java field to DB column
    private String currentFeeling; // Changed to camelCase

    @Column("preferred_feeling") // Explicitly map Java field to DB column
    private String preferredFeeling; // Changed to camelCase

    // Note: Lombok handles constructors, getters, and setters.
    // If not using Lombok, you'd add them manually with the new field names.
}