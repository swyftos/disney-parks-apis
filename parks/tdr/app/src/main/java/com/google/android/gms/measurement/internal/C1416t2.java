package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class C1416t2 {
    final Context a;
    String b;
    String c;
    String d;
    Boolean e;
    long f;
    com.google.android.gms.internal.measurement.Y g;
    boolean h;
    final Long i;
    String j;

    @VisibleForTesting
    public C1416t2(Context context, com.google.android.gms.internal.measurement.Y y, Long l) {
        this.h = true;
        C0819m.l(context);
        Context applicationContext = context.getApplicationContext();
        C0819m.l(applicationContext);
        this.a = applicationContext;
        this.i = l;
        if (y != null) {
            this.g = y;
            this.b = y.f;
            this.c = y.e;
            this.d = y.d;
            this.h = y.c;
            this.f = y.b;
            this.j = y.h;
            Bundle bundle = y.g;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
