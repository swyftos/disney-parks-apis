package com.assaabloy.seos.access.domain;

import com.assaabloy.seos.access.crypto.SymmetricKey;

/* JADX INFO: loaded from: classes13.dex */
public interface KeyProtectionWrapProvider {
    AdfKeysetProtectedKey protect(SymmetricKey symmetricKey);
}
