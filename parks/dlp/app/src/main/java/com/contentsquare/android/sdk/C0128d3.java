package com.contentsquare.android.sdk;

import com.contentsquare.android.core.CoreModule;
import com.contentsquare.android.core.utils.JsonConfigFeatureFlagNames;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0128d3 extends Lambda implements Function0<Boolean> {
    public static final C0128d3 a = new C0128d3();

    public C0128d3() {
        super(0);
    }

    public final Object invoke() {
        return Boolean.valueOf(C0322x0.a(CoreModule.INSTANCE.getInstance(), JsonConfigFeatureFlagNames.ENABLE_HEAP_TRIPLET));
    }
}
