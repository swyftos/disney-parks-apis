package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class n4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f30187a;

    @VisibleForTesting
    public n4(Context context) {
        C2608m.l(context);
        Context applicationContext = context.getApplicationContext();
        C2608m.l(applicationContext);
        this.f30187a = applicationContext;
    }
}
