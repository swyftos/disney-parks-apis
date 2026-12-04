package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class T7 {

    @NotNull
    public final Q7 a;

    @NotNull
    public final C0141e6 b;

    @NotNull
    public final PreferencesStore c;

    public T7(@NotNull Q7 q7, @NotNull C0141e6 c0141e6, @NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(q7, "scrollRecorder");
        Intrinsics.checkNotNullParameter(c0141e6, "snapshotPausingController");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = q7;
        this.b = c0141e6;
        this.c = preferencesStore;
    }
}
