package com.amplitude.id;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/amplitude/id/FileIdentityStorageProvider;", "Lcom/amplitude/id/IdentityStorageProvider;", "()V", "getIdentityStorage", "Lcom/amplitude/id/IdentityStorage;", "configuration", "Lcom/amplitude/id/IdentityConfiguration;", DatabaseConstants.ID_FIELD}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileIdentityStorageProvider implements IdentityStorageProvider {
    @Override // com.amplitude.id.IdentityStorageProvider
    @NotNull
    public IdentityStorage getIdentityStorage(@NotNull IdentityConfiguration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new FileIdentityStorage(configuration);
    }
}
