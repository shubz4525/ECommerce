package com.shubz.ecommerce.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {

    private Long id;

    @NotBlank
    @Size(min = 2, max = 120)
    private String name;

    @Size(max = 500)
    private String description;
}
