package com.minibank.core.dto.account;

import com.minibank.core.enums.AccountType;

public record AccountPreview(AccountType type, String balance) {}
