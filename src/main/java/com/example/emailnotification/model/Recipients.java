package com.example.emailnotification.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Represents an email recipient with address and optional name.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Email recipient information")
public class Recipients {
    
    @Valid
    @Schema(description = "Email details")
    private EmailDetails email;

    /**
     * Inner class representing email address and optional name.
     */
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "Email address details")
    public static class EmailDetails {
        
        @NotBlank(message = "Email address is required")
        @Email(message = "Invalid email format")
        @Schema(description = "Email address of the recipient", 
                example = "user@example.com",
                required = true)
        private String address;
        
        @Schema(description = "Display name of the recipient (optional)",
                example = "John Doe")
        private String name;
        
        /**
         * Convenience constructor for creating an Email with just an address.
         * @param address The email address
         */
        public EmailDetails(String address) {
            this.address = address;
        }
    }
}