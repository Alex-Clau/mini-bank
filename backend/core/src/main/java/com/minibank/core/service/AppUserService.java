package com.minibank.core.service;

import com.minibank.core.dto.appuser.AppUserCreateRequest;
import com.minibank.core.dto.appuser.AppUserPreview;
import com.minibank.core.dto.appuser.AppUserUpdateRequest;
import com.minibank.core.peristence.repository.AppUserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class AppUserService {
    private final AppUserRepository appUserRepository;

    public AppUserPreview createUser(AppUserCreateRequest request) {
        return new AppUserPreview("alex", "alex@gmail.com");
    }

    public void updateUser(UUID id, AppUserUpdateRequest request) {
        var user = appUserRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        user.getUser().setName(request.name());

        appUserRepository.save(user);
    }

    public void deleteUser(UUID id) {
        appUserRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("User not found"));

        appUserRepository.deleteById(id);
    }
}
