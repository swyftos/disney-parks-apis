package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class F6 {

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final Logger c;

    public F6(String str) {
        Logger logger = new Logger("SrmPayloadSplitter");
        Intrinsics.checkNotNullParameter(str, "appVersion");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = str;
        this.b = 8388608;
        this.c = logger;
    }
}
