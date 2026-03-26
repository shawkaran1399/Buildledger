package com.buildledger.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import java.time.LocalDate;

@Data
public class AuditRequest {

    @NotBlank(message = "Scope is required")
    @Size(max = 300)
    private String scope;

    @Size(max = 1000)
    private String findings;

    @NotNull(message = "Date is required")
    private LocalDate date;
}
