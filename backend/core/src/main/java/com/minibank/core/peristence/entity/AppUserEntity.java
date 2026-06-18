package com.minibank.core.peristence.entity;

import com.minibank.common.entity.AbstractEntity;
import com.minibank.system.auth.persistence.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "core_user")
public class AppUserEntity extends AbstractEntity {

    @Id
    private UUID id;

    @OneToOne(optional = false, fetch = FetchType.LAZY, orphanRemoval = true, cascade = CascadeType.ALL)
    @JoinColumn(name = "id")
    @MapsId
    private UserEntity user;

    @OneToMany(mappedBy = "appUser",orphanRemoval = true, cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    @OrderBy(value = "createdAt")
    private List<AccountEntity> accounts;
}
