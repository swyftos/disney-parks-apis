package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class n4 {
    final Context a;

    @VisibleForTesting
    public n4(Context context) {
        C0819m.l(context);
        Context applicationContext = context.getApplicationContext();
        C0819m.l(applicationContext);
        this.a = applicationContext;
    }
}
