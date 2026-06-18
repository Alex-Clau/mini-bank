package com.minibank.core.mapper;

import com.minibank.core.dto.appuser.AppUser;
import com.minibank.core.dto.appuser.AppUserPreview;
import com.minibank.core.peristence.entity.AppUserEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MapperConfig;

@Mapper
@MapperConfig(componentModel = "spring", uses = AccountMapper.class)
public interface AppUserMapper {
    AppUserPreview toDto(AppUserEntity entity);

    AppUser toDtoExtended(AppUserEntity entity);
}
