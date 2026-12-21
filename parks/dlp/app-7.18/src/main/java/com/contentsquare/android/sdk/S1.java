package com.contentsquare.android.sdk;

import com.amplitude.android.migration.DatabaseConstants;
import com.contentsquare.android.api.model.SrWrappedProtoEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class S1 {

    @NotNull
    public final H1 a;

    public S1(@NotNull H1 h1) {
        Intrinsics.checkNotNullParameter(h1, "eventsProvidersManager");
        this.a = h1;
    }

    public final void a(@NotNull SrWrappedProtoEvent srWrappedProtoEvent) {
        Intrinsics.checkNotNullParameter(srWrappedProtoEvent, "newEvent");
        H1 h1 = this.a;
        synchronized (h1) {
            Intrinsics.checkNotNullParameter(srWrappedProtoEvent, DatabaseConstants.EVENT_FIELD);
            h1.a.add(srWrappedProtoEvent);
        }
    }
}
