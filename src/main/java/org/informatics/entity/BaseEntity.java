package org.informatics.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.ToString;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@MappedSuperclass
@Getter
@ToString
public abstract class BaseEntity {
    @Id
    @Column(name = "ID")
    @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
    private UUID id;
}