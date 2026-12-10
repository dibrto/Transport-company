package org.informatics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@ToString(callSuper = true)
@Entity
@Table(name = "TransportCompanies",
        uniqueConstraints = @UniqueConstraint( name = "UQ_TransportCompanies_EIK", columnNames = {"EIK"}),
        check = @CheckConstraint(name = "CK_TransportCompanies_EIK", constraint = "LEN(EIK) IN (9, 13)")
)
public class TransportCompany extends BaseEntity  {
    @NotBlank
    @Size(max = 100)
    @Column(name = "Name", length = 100, nullable = false)
    private String name;

    @NotBlank
    @Pattern(regexp = "\\d{9}|\\d{13}", message = "EIK must be 9 or 13 digits")
    @Column(name = "EIK", length = 13, nullable = false)
    private String eik;

    @NotBlank
    @Size(max = 255)
    @Column(name = "Address", length = 255, nullable = false)
    private String address;
}