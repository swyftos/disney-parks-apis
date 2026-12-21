package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class I8 {

    @NotNull
    public final H1 a;

    public I8(@NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = h1;
    }

    public final void a(@NotNull E8 e8) {
        Intrinsics.checkNotNullParameter(e8, "newEvent");
        H1 h1 = this.a;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(e8, DatabaseConstants.EVENT_FIELD);
            h1.a.add(e8);
        }
    }
}
