package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class H6 implements T3 {

    @NotNull
    public final PreferencesStore a;

    public H6(@NotNull PreferencesStore preferencesStore) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        this.a = preferencesStore;
    }

    @Override // com.contentsquare.android.sdk.T3
    @NotNull
    public final int a() {
        PreferencesStore preferencesStore = this.a;
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        U3 y3 = new Y3(preferencesStore);
        V3.a aVar = V3.a;
        Intrinsics.checkNotNullParameter(y3, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "other");
        if (!y3.a()) {
            y3 = aVar;
        }
        return y3.getType();
    }

    @Override // com.contentsquare.android.sdk.T3
    public final boolean b() {
        PreferencesStore preferencesStore = this.a;
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        U3 y3 = new Y3(preferencesStore);
        U3 u3 = V3.a;
        Intrinsics.checkNotNullParameter(y3, "<this>");
        Intrinsics.checkNotNullParameter(u3, "other");
        if (!y3.a()) {
            y3 = u3;
        }
        return !Intrinsics.areEqual(y3, u3);
    }
}
