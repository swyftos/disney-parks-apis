package com.google.android.gms.internal.maps;

import K4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzab extends zza implements zzad {
    zzab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IPolygonDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final boolean X3(zzad zzadVar) throws RemoteException {
        Parcel parcelS = S();
        a.f(parcelS, zzadVar);
        Parcel parcelG = G(19, parcelS);
        boolean zG = a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.internal.maps.zzad
    public final int a() throws RemoteException {
        Parcel parcelG = G(20, S());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }
}
