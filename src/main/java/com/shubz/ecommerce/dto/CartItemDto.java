package com.shubz.ecommerce.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {

    @NotNull
    private Long productId;

    @Min(1)
    private int quantity;
}
