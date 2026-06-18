package com.minibank.core.controller;

import com.minibank.core.dto.appuser.AppUser;
import com.minibank.core.dto.appuser.AppUserCreateRequest;
import com.minibank.core.dto.appuser.AppUserPreview;
import com.minibank.core.dto.appuser.AppUserUpdateRequest;
import com.minibank.core.service.AppUserReader;
import com.minibank.core.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class AppUserController implements AppUserControllerApi{
    private final AppUserReader appUserReader;
    private final AppUserService appUserService;

    @Override
    public ResponseEntity<AppUserPreview> getUser(UUID id) {
        return ResponseEntity.ok(appUserReader.getUser(id));
    }

    @Override
    public ResponseEntity<AppUser> getUserExtended(UUID id) {
        return ResponseEntity.ok(appUserReader.getUserExtended(id));
    }

    @Override
    public ResponseEntity<Page<AppUserPreview>> getAllUsers(Pageable pageable) {
        return ResponseEntity.ok(appUserReader.getAllUsers(pageable));
    }

    @Override
    public ResponseEntity<AppUserPreview> createUser(AppUserCreateRequest request) {
        return ResponseEntity.ok(appUserService.createUser(request));
    }

    @Override
    public ResponseEntity<Void> updateUser(UUID id, AppUserUpdateRequest request) {
        appUserService.updateUser(id, request);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> deleteUser(UUID id) {
        appUserService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
