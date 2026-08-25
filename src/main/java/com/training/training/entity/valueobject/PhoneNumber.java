package com.training.training.entity.valueobject;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PhoneNumber(

        @NotBlank
        @Pattern(
                regexp = "^(970|972)$",
                message = "Country code must be 970 or 972"
        )
        String countryCode,

        @NotBlank
        @Pattern(
                regexp = "^\\d{7,15}$",
                message = "Invalid phone number"
        )
        String number,

        boolean primary
) {
}