package com.minibank.core.mapper;

import com.minibank.core.dto.account.AccountPreview;
import com.minibank.core.peristence.entity.AccountEntity;
import org.mapstruct.Mapper;

@Mapper
public interface AccountMapper {
    AccountPreview toDto(AccountEntity entity);
}
