package com.contentsquare.android.sdk;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0333v implements InterfaceC0355x3 {

    @NotNull
    public final C0351x a;

    @NotNull
    public final Handler b;
    public Runnable c;
    public boolean d;

    public C0333v(@NotNull C0351x c0351x, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(c0351x, "animationSupervisor");
        Intrinsics.checkNotNullParameter(handler, "uiHandler");
        this.a = c0351x;
        this.b = handler;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0355x3
    public final void a(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
        View decorView = window.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "window.decorView");
        boolean z = this.d;
        boolean zA = this.a.a(decorView);
        this.d = zA;
        if (!z || zA) {
            return;
        }
        Handler handler = this.b;
        Runnable runnable = this.c;
        if (runnable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("onDrawRunnable");
            runnable = null;
        }
        handler.post(runnable);
    }
}
