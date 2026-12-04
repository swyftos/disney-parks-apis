package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0889e0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ Activity e;
    final /* synthetic */ String f;
    final /* synthetic */ String g;
    final /* synthetic */ F0 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0889e0(F0 f0, Activity activity, String str, String str2) {
        super(f0, true);
        this.h = f0;
        this.e = activity;
        this.f = str;
        this.g = str2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.h.i)).setCurrentScreen(ObjectWrapper.r4(this.e), this.f, this.g, this.a);
    }
}
