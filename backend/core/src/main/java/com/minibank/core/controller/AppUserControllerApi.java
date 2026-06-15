package com.minibank.core.controller;

import com.minibank.core.dto.appuser.AppUser;
import com.minibank.core.dto.appuser.AppUserCreateRequest;
import com.minibank.core.dto.appuser.AppUserPreview;
import com.minibank.core.dto.appuser.AppUserUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequestMapping("/user")
public interface AppUserControllerApi {

    @GetMapping("/{id}")
    ResponseEntity<AppUserPreview> getUser(@PathVariable UUID id);

    @GetMapping("/{id}/extended")
    ResponseEntity<AppUser> getUserExtended(@PathVariable UUID id);

    @GetMapping
    ResponseEntity<Page<AppUserPreview>> getAllUsers(@PageableDefault(size = 10, page = 0) Pageable pageable);

    @PostMapping
    ResponseEntity<AppUserPreview> createUser(@RequestBody @Valid AppUserCreateRequest request);

    @PatchMapping("/{id}")
    ResponseEntity<Void> updateUser(@PathVariable UUID id, @RequestBody @Valid AppUserUpdateRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteUser(@PathVariable UUID id);
}
