package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class C3205t2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f30307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f30308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f30309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f30310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f30311e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f30312f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    com.google.android.gms.internal.measurement.Y f30313g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f30314h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f30315i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f30316j;

    @VisibleForTesting
    public C3205t2(Context context, com.google.android.gms.internal.measurement.Y y10, Long l10) {
        this.f30314h = true;
        C2608m.l(context);
        Context applicationContext = context.getApplicationContext();
        C2608m.l(applicationContext);
        this.f30307a = applicationContext;
        this.f30315i = l10;
        if (y10 != null) {
            this.f30313g = y10;
            this.f30308b = y10.f27326f;
            this.f30309c = y10.f27325e;
            this.f30310d = y10.f27324d;
            this.f30314h = y10.f27323c;
            this.f30312f = y10.f27322b;
            this.f30316j = y10.f27328h;
            Bundle bundle = y10.f27327g;
            if (bundle != null) {
                this.f30311e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
