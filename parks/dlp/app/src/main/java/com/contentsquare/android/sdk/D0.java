package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class D0 extends Lambda implements Function0<Logger> {
    public static final D0 a = new D0();

    public D0() {
        super(0);
    }

    public final Object invoke() {
        return new Logger("PerformanceDataProviderStat");
    }
}
