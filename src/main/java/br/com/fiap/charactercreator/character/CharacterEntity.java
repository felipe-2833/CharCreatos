package br.com.fiap.charactercreator.character;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CharacterEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{character.name.notblank}")
    @Size(min = 1, max = 40, message = "{character.name.size}")
    private String name;

    @NotBlank(message = "{character.species.notblank}")
    @Pattern(regexp = "HUMAN|CYBORG|ALIEN|ANDROID", message = "{character.species.pattern}")
    private Species species;

    @Min(value = 1, message = "{caracter.startingLevel.min}")
    @Max(value = 100, message = "{caracter.startingLevel.max}")
    private int startingLevel;

    @NotBlank(message = "{character.specialAbility.notblank}")
    @Size(min = 5, max = 60, message = "{character.specialAbility.size}")
    private String specialAbility;

    @Size(min = 5, max = 280, message = "{character.bio.size}")
    private String bio;

    @PastOrPresent(message = "{character.creationDate.pastOrPresent}")
    private LocalDate creationDate;
}
