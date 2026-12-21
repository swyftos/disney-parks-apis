package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class T7 {

    @NotNull
    public final Q7 a;

    @NotNull
    public final C0171e6 b;

    @NotNull
    public final PreferencesStore c;

    public T7(@NotNull Q7 q7, @NotNull C0171e6 c0171e6, @NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(q7, "scrollRecorder");
        Intrinsics.checkNotNullParameter(c0171e6, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = q7;
        this.b = c0171e6;
        this.c = preferencesStore;
    }
}
