package com.google.android.gms.internal.maps;

import K4.a;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzah extends zza implements zzaj {
    zzah(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final boolean O0(zzaj zzajVar) throws RemoteException {
        Parcel parcelS = S();
        a.f(parcelS, zzajVar);
        Parcel parcelG = G(8, parcelS);
        boolean zG = a.g(parcelG);
        parcelG.recycle();
        return zG;
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final void b() throws RemoteException {
        V(2, S());
    }

    @Override // com.google.android.gms.internal.maps.zzaj
    public final int f() throws RemoteException {
        Parcel parcelG = G(9, S());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }
}
