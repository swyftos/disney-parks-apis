package com.contentsquare.android.sdk;

import android.app.Application;
import android.content.Intent;
import com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.OverlayService;
import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.features.preferences.PreferencesStore;
import com.contentsquare.android.core.utils.ExtensionsKt;
import com.contentsquare.android.internal.features.initialize.CsApplicationModule;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0228k3 {

    @NotNull
    public final Application a;

    @NotNull
    public final com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a b;

    @NotNull
    public final PreferencesStore c;

    @NotNull
    public final C0186g1 d;

    @NotNull
    public final Logger e;
    public int f;

    public C0228k3(@NotNull Application application, @NotNull com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.a aVar, @NotNull PreferencesStore preferencesStore, @NotNull C0186g1 c0186g1) {
        Intrinsics.checkNotNullParameter(application, "applicationContext");
        Intrinsics.checkNotNullParameter(aVar, "overlayLayoutManager");
        Intrinsics.checkNotNullParameter(preferencesStore, "preferencesStore");
        Intrinsics.checkNotNullParameter(c0186g1, "drawOverlaysChecker");
        this.a = application;
        this.b = aVar;
        this.c = preferencesStore;
        this.d = c0186g1;
        this.e = new Logger("ClientModeNavigator");
    }

    public final boolean a() {
        if (!this.d.a(this.a)) {
            this.e.d("Cannot enable cs-in-app, permission not granted.");
            return false;
        }
        this.e.i("Client mode enabled");
        CsApplicationModule.getInstance(this.a).getSdkManager().a();
        ExtensionsKt.startServiceSafely(this.a, new Intent(this.a, (Class<?>) OverlayService.class));
        this.f = 1;
        return true;
    }
}
