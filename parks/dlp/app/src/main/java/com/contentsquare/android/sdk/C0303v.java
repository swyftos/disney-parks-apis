package com.contentsquare.android.sdk;

import android.os.Handler;
import android.view.View;
import android.view.Window;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0303v implements InterfaceC0325x3 {

    @NotNull
    public final C0321x a;

    @NotNull
    public final Handler b;
    public Runnable c;
    public boolean d;

    public C0303v(@NotNull C0321x c0321x, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(c0321x, "animationSupervisor");
        Intrinsics.checkNotNullParameter(handler, "uiHandler");
        this.a = c0321x;
        this.b = handler;
    }

    @Override // com.contentsquare.android.sdk.InterfaceC0325x3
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
