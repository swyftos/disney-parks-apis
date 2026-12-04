package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
public final class C0208l3 extends Lambda implements Function0<Logger> {
    public static final C0208l3 a = new C0208l3();

    public C0208l3() {
        super(0);
    }

    public final Object invoke() {
        return new Logger("NetworkAgent");
    }
}
