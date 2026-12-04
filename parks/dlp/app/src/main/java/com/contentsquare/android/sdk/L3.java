package com.contentsquare.android.sdk;

import android.app.Application;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class L3 {

    @NotNull
    public final Application a;

    @NotNull
    public final v8 b;

    @NotNull
    public final Logger c;

    public L3(@NotNull Application application, @NotNull v8 v8Var) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(v8Var, "viewUtil");
        this.a = application;
        this.b = v8Var;
        this.c = new Logger("PathGenerator");
    }
}
