package com.disney.id.android.core.migration.crypto;

import com.couchbase.lite.internal.core.C4Constants;
import java.security.GeneralSecurityException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/migration/crypto/Crypto;", C4Constants.LogDomain.DEFAULT, "isAvailable", C4Constants.LogDomain.DEFAULT, "encrypt", C4Constants.LogDomain.DEFAULT, "plainBytes", "decrypt", "cipherBytes", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface Crypto {
    @Nullable
    byte[] decrypt(@NotNull byte[] cipherBytes) throws GeneralSecurityException;

    @Nullable
    byte[] encrypt(@NotNull byte[] plainBytes) throws GeneralSecurityException;

    boolean isAvailable();
}
