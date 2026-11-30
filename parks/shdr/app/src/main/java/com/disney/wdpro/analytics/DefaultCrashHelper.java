package com.disney.wdpro.analytics;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class DefaultCrashHelper implements CrashHelper {
    @Override // com.disney.wdpro.analytics.CrashHelper
    public void sendBreadcrumb(String crumb) {
        Intrinsics.checkNotNullParameter(crumb, "crumb");
    }
}
