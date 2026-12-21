package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.y5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0366y5 implements T3 {

    @NotNull
    public final PreferencesStore a;

    @NotNull
    public final DeviceInfo b;

    public C0366y5(@NotNull PreferencesStore preferencesStore, @NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.a = preferencesStore;
        this.b = deviceInfo;
    }

    @Override // com.contentsquare.android.sdk.T3
    @NotNull
    public final int a() {
        return c().getType();
    }

    @Override // com.contentsquare.android.sdk.T3
    public final boolean b() {
        return !Intrinsics.areEqual(c(), V3.a);
    }

    public final U3 c() {
        PreferencesStore preferencesStore = this.a;
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        U3 w3 = new W3(preferencesStore);
        PreferencesStore preferencesStore2 = this.a;
        DeviceInfo deviceInfo = this.b;
        Intrinsics.checkNotNullParameter(preferencesStore2, "preferencesStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        X3 x3 = new X3(preferencesStore2, deviceInfo);
        Intrinsics.checkNotNullParameter(w3, "<this>");
        Intrinsics.checkNotNullParameter(x3, "other");
        if (!w3.a()) {
            w3 = x3.a() ? x3 : V3.a;
        }
        PreferencesStore preferencesStore3 = this.a;
        Intrinsics.checkNotNullParameter(preferencesStore3, "preferencesStore");
        Z3 z3 = new Z3(preferencesStore3);
        Intrinsics.checkNotNullParameter(w3, "<this>");
        Intrinsics.checkNotNullParameter(z3, "other");
        if (!w3.a()) {
            w3 = z3.a() ? z3 : V3.a;
        }
        PreferencesStore preferencesStore4 = this.a;
        Intrinsics.checkNotNullParameter(preferencesStore4, "preferencesStore");
        Y3 y3 = new Y3(preferencesStore4);
        Intrinsics.checkNotNullParameter(w3, "<this>");
        Intrinsics.checkNotNullParameter(y3, "other");
        return (w3.a() && y3.a()) ? w3 : V3.a;
    }
}
