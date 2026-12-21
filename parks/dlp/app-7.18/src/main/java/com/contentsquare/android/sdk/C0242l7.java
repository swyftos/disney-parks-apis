package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.system.DeviceInfo;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0242l7 {

    @NotNull
    public final PreferencesStore a;

    @NotNull
    public final DeviceInfo b;

    @NotNull
    public final Lazy c;

    @NotNull
    public final Lazy d;

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.l7$a */
    public static final class a extends Lambda implements Function0<C0366y5> {
        public a() {
            super(0);
        }

        public final Object invoke() {
            C0242l7 c0242l7 = C0242l7.this;
            return new C0366y5(c0242l7.a, c0242l7.b);
        }
    }

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.l7$b */
    public static final class b extends Lambda implements Function0<H6> {
        public b() {
            super(0);
        }

        public final Object invoke() {
            return new H6(C0242l7.this.a);
        }
    }

    public C0242l7(@NotNull PreferencesStore preferencesStore, @NotNull DeviceInfo deviceInfo) {
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        this.a = preferencesStore;
        this.b = deviceInfo;
        this.c = LazyKt.lazy(new a());
        this.d = LazyKt.lazy(new b());
    }
}
