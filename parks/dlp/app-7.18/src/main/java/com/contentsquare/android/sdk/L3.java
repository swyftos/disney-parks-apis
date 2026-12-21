package com.contentsquare.android.sdk;

import android.app.Application;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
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
