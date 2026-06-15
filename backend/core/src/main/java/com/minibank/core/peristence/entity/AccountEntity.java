package com.minibank.core.peristence.entity;

import com.minibank.common.entity.AbstractEntity;
import com.minibank.core.enums.AccountType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Getter
@Setter
@Table(name = "core_account")
public class AccountEntity extends AbstractEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private BigDecimal balance;

    private AccountType type;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private AppUserEntity appUser;
}
