package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class P3 extends Lambda implements Function0<Logger> {
    public static final P3 a = new P3();

    public P3() {
        super(0);
    }

    public final Object invoke() {
        return new Logger("PerformanceAgent");
    }
}
