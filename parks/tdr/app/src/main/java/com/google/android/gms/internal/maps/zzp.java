package com.google.android.gms.internal.maps;

import K4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzp extends zza implements zzr {
    zzp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IIndoorBuildingDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzr
    public final int f() throws RemoteException {
        Parcel parcelG = G(6, S());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    @Override // com.google.android.gms.internal.maps.zzr
    public final boolean z2(zzr zzrVar) throws RemoteException {
        Parcel parcelS = S();
        a.f(parcelS, zzrVar);
        Parcel parcelG = G(5, parcelS);
        boolean zG = a.g(parcelG);
        parcelG.recycle();
        return zG;
    }
}
