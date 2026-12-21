package com.contentsquare.android.sdk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Y7 {

    @NotNull
    public final W7 a;

    @NotNull
    public final C0171e6 b;

    public Y7(@NotNull W7 w7, @NotNull C0171e6 c0171e6) {
        Intrinsics.checkNotNullParameter(w7, "scrollRecorder");
        Intrinsics.checkNotNullParameter(c0171e6, "snapshotPausingController");
        this.a = w7;
        this.b = c0171e6;
    }
}
