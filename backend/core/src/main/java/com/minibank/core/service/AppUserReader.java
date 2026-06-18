package com.minibank.core.service;

import com.minibank.core.dto.appuser.AppUser;
import com.minibank.core.dto.appuser.AppUserPreview;
import com.minibank.core.mapper.AppUserMapper;
import com.minibank.core.peristence.entity.AppUserEntity;
import com.minibank.core.peristence.repository.AppUserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class AppUserReader {
    private final AppUserRepository appUserRepository;
    private final AppUserMapper appUserMapper;

    public AppUserPreview getUser(UUID id){
        var user = appUserRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        return appUserMapper.toDto(user);
    }

    public AppUser getUserExtended(UUID id){
        var user = appUserRepository.findByIdExtended(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        return appUserMapper.toDtoExtended(user);
    }

    public Page<AppUserPreview> getAllUsers(Pageable pageable){
        PageRequest pageRequest = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by("createdAt"));
        Page<AppUserEntity> users = appUserRepository.findAll(pageRequest);

        return users.map(appUserMapper::toDto);
    }
}
