package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzbf extends com.google.android.gms.internal.maps.zzb implements zzbg {
    public zzbf() {
        super("com.google.android.gms.maps.internal.IOnPolygonClickListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        com.google.android.gms.internal.maps.zzad zzadVarS = com.google.android.gms.internal.maps.zzac.S(parcel.readStrongBinder());
        K4.a.b(parcel);
        a1(zzadVarS);
        parcel2.writeNoException();
        return true;
    }
}
