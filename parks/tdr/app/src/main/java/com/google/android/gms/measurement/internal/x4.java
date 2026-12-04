package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class x4 implements T4.s {
    public final zzci a;
    final /* synthetic */ AppMeasurementDynamiteService b;

    x4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.b = appMeasurementDynamiteService;
        this.a = zzciVar;
    }

    @Override // T4.s
    public final void a(String str, String str2, Bundle bundle, long j) {
        try {
            this.a.d0(str, str2, bundle, j);
        } catch (RemoteException e) {
            W1 w1 = this.b.f;
            if (w1 != null) {
                w1.b().w().b("Event listener threw exception", e);
            }
        }
    }
}
