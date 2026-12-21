package com.allegion.accessblecredential.utility;

import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0006¨\u0006\t"}, d2 = {"Lcom/allegion/accessblecredential/utility/ValidationUtility;", "", "()V", "populatedValidCredentialFormat", "", "credential", "", "populatedValidData", "data", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ValidationUtility {

    @NotNull
    public static final ValidationUtility INSTANCE = new ValidationUtility();

    private ValidationUtility() {
    }

    public final boolean populatedValidCredentialFormat(@Nullable String credential) {
        if (credential == null || credential.length() <= 0) {
            return false;
        }
        return (StringsKt.contains$default(credential, "0x", false, 2, (Object) null) && credential.length() == 39) || credential.length() == 23;
    }

    public final boolean populatedValidData(@Nullable String data) {
        return data != null && data.length() > 0;
    }
}
