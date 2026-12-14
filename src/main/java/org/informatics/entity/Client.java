package org.informatics.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.informatics.validators.ValidEik;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(callSuper = true)
@Entity
@Table(name = "Clients",
        uniqueConstraints = @UniqueConstraint( name = "UQ_Clients_Company_ID_EIK", columnNames = {"Company_ID", "EIK"}),
        check = @CheckConstraint(name = "CK_Clients_EIK", constraint = "LEN(EIK) IN (9, 13) AND EIK NOT LIKE '%[^0-9]%'")
)
public class Client extends BaseEntity  {
    @NotNull
    @ToString.Exclude
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "Company_ID", foreignKey = @ForeignKey(name = "FK_Clients_Company_ID"))
    private Company company;

    @NotBlank
    @Size(max = 100)
    @Column(name = "Name", length = 100, nullable = false)
    private String name;

    @NotBlank
    @ValidEik
    @Column(name = "EIK", length = 13, nullable = false)
    private String eik;

    @NotBlank
    @Size(max = 255)
    @Column(name = "Address", length = 255, nullable = false)
    private String address;

    @NotBlank
    @Size(max = 20)
    @Column(name = "Phone", length = 20, nullable = false)
    private String phone;
}