package ie.spring.heroes.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CreateCartoonDTO(
        @NotEmpty(message = "Title cannot be empty")
        String title,
        
        String creator,
        
        @NotNull(message = "Year appeared is required")
        Integer yearAppeared,
        
        String genre,
        
        String studio
) {
}

