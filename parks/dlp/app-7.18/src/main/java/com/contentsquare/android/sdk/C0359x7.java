package com.contentsquare.android.sdk;

import android.os.Handler;
import androidx.annotation.UiThread;
import com.contentsquare.android.core.utils.SystemInstantiable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0359x7 {

    @NotNull
    public final SystemInstantiable a;

    @NotNull
    public final Handler b;
    public long c;
    public long d;

    public C0359x7(@NotNull SystemInstantiable systemInstantiable, @NotNull Handler handler, long j) {
        Intrinsics.checkNotNullParameter(systemInstantiable, "systemInstantiable");
        Intrinsics.checkNotNullParameter(handler, "uiHandler");
        this.a = systemInstantiable;
        this.b = handler;
        this.c = j;
    }

    @UiThread
    public final void a(Runnable runnable, long j) {
        if (this.a.currentTimeMillis() - this.d > j) {
            this.d = this.a.currentTimeMillis();
            this.b.post(runnable);
        }
    }
}
