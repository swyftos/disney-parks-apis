package com.contentsquare.android.sdk;

import com.contentsquare.android.core.communication.sessionreplay.ViewLight;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0107b2 extends Lambda implements Function1<ViewLight, Boolean> {
    public static final C0107b2 a = new C0107b2();

    public C0107b2() {
        super(1);
    }

    public final Object invoke(Object obj) {
        ViewLight viewLight = (ViewLight) obj;
        Intrinsics.checkNotNullParameter(viewLight, "it");
        return Boolean.valueOf(viewLight.getIsClickable());
    }
}
