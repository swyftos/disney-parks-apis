package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.SymmetricKey;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public interface KeyProtectionUnwrapProvider {
    SymmetricKey unwrap(AdfKeysetProtectedKey adfKeysetProtectedKey);
}
