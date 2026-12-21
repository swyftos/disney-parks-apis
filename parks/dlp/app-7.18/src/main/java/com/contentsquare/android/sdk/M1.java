package com.contentsquare.android.sdk;

import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class M1 extends Lambda implements Function0<L4> {
    public final /* synthetic */ D5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M1(D5 d5) {
        super(0);
        this.a = d5;
    }

    public final Object invoke() {
        return this.a.b.isFeatureFlagEnabled(JsonConfigFeatureFlagNames.SESSION_RECORDING_ENABLED) ? L4.EVALUATE : L4.PROPAGATE_STOP;
    }
}
