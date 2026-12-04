package com.contentsquare.android.sdk;

import com.contentsquare.android.api.model.SrWrappedProtoEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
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
            Intrinsics.checkNotNullParameter(srWrappedProtoEvent, "event");
            h1.a.add(srWrappedProtoEvent);
        }
    }
}
