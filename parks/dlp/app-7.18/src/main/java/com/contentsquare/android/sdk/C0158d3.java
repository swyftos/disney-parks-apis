package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0158d3 extends Lambda implements Function0<Boolean> {
    public static final C0158d3 a = new C0158d3();

    public C0158d3() {
        super(0);
    }

    public final Object invoke() {
        return Boolean.valueOf(C0352x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.ENABLE_HEAP_TRIPLET));
    }
}
