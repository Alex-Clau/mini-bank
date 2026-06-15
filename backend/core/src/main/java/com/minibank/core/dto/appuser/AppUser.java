package com.minibank.core.dto.appuser;

import com.minibank.core.dto.account.AccountPreview;
import java.util.List;

public record AppUser(String name, String email, List<AccountPreview> accounts) {
}
