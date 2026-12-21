package com.amplitude.core.utilities;

import com.amplitude.core.Amplitude;
import com.amplitude.core.Storage;
import com.amplitude.core.StorageProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/amplitude/core/utilities/FileStorageProvider;", "Lcom/amplitude/core/StorageProvider;", "()V", "getStorage", "Lcom/amplitude/core/Storage;", "amplitude", "Lcom/amplitude/core/Amplitude;", "prefix", "", "core"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FileStorageProvider implements StorageProvider {
    @Override // com.amplitude.core.StorageProvider
    @NotNull
    public Storage getStorage(@NotNull Amplitude amplitude, @Nullable String prefix) {
        Intrinsics.checkNotNullParameter(amplitude, "amplitude");
        return new FileStorage(amplitude.getConfiguration().getInstanceName(), amplitude.getConfiguration().getLoggerProvider().getLogger(amplitude), prefix, amplitude.getDiagnostics());
    }
}
