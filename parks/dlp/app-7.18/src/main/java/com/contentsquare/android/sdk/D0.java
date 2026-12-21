package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class D0 extends Lambda implements Function0<Logger> {
    public static final D0 a = new D0();

    public D0() {
        super(0);
    }

    public final Object invoke() {
        return new Logger("PerformanceDataProviderStat");
    }
}
