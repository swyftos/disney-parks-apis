package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class x4 implements S4.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzci f30380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f30381b;

    x4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f30381b = appMeasurementDynamiteService;
        this.f30380a = zzciVar;
    }

    @Override // S4.s
    public final void a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f30380a.d0(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            W1 w10 = this.f30381b.f29492f;
            if (w10 != null) {
                w10.b().w().b("Event listener threw exception", e10);
            }
        }
    }
}
