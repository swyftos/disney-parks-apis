package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0372z2 {

    @NotNull
    public final PreferencesStore a;

    @NotNull
    public final Logger b;

    @NotNull
    public final C0249m4 c;

    public C0372z2(@NotNull PreferencesStore preferencesStore, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferences");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = preferencesStore;
        this.b = logger;
        this.c = new C0249m4();
    }
}
