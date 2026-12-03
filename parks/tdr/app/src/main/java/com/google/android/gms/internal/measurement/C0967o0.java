package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0967o0 extends AbstractRunnableC1015v0 {
    final /* synthetic */ String e;
    final /* synthetic */ Object f;
    final /* synthetic */ F0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0967o0(F0 f0, boolean z, int i, String str, Object obj, Object obj2, Object obj3) {
        super(f0, false);
        this.g = f0;
        this.e = str;
        this.f = obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractRunnableC1015v0
    final void a() throws RemoteException {
        ((zzcc) C0819m.l(this.g.i)).logHealthData(5, this.e, ObjectWrapper.r4(this.f), ObjectWrapper.r4(null), ObjectWrapper.r4(null));
    }
}
