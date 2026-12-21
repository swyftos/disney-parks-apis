package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzar;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzaf extends zzar {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ f f29459f;

    zzaf(l lVar, f fVar) {
        this.f29459f = fVar;
    }

    @Override // com.google.android.gms.maps.internal.zzas
    public final void V2(IGoogleMapDelegate iGoogleMapDelegate) throws RemoteException {
        this.f29459f.c(new c(iGoogleMapDelegate));
    }
}
