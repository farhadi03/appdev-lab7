package ie.spring.heroes.dtos;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStudioDTO {
    @NotNull(message = "ID is required")
    private Integer id;
    
    @NotEmpty(message = "Studio name cannot be empty")
    private String studio;
}

