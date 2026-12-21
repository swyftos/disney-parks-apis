package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzci;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class w4 implements S4.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzci f30369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f30370b;

    w4(AppMeasurementDynamiteService appMeasurementDynamiteService, zzci zzciVar) {
        this.f30370b = appMeasurementDynamiteService;
        this.f30369a = zzciVar;
    }

    @Override // S4.r
    public final void a(String str, String str2, Bundle bundle, long j10) {
        try {
            this.f30369a.d0(str, str2, bundle, j10);
        } catch (RemoteException e10) {
            W1 w10 = this.f30370b.f29492f;
            if (w10 != null) {
                w10.b().w().b("Event interceptor threw exception", e10);
            }
        }
    }
}
