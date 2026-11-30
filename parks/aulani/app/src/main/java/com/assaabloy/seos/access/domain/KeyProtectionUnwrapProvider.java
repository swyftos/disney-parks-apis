package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.SymmetricKey;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface KeyProtectionUnwrapProvider {
    SymmetricKey unwrap(AdfKeysetProtectedKey adfKeysetProtectedKey);
}
