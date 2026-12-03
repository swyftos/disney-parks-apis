package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzar;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzaf extends zzar {
    final /* synthetic */ f f;

    zzaf(l lVar, f fVar) {
        this.f = fVar;
    }

    @Override // com.google.android.gms.maps.internal.zzas
    public final void U2(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        this.f.d(new c(iGoogleMapDelegate));
    }
}
