package com.contentsquare.android.sdk;

import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0137b2 extends Lambda implements Function1<ViewLight, Boolean> {
    public static final C0137b2 a = new C0137b2();

    public C0137b2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ViewLight viewLight = (ViewLight) obj;
        Intrinsics.checkNotNullParameter(viewLight, "it");
        return Boolean.valueOf(viewLight.getIsClickable());
    }
}
