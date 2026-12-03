package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzav extends com.google.android.gms.internal.maps.zzb implements zzaw {
    public zzav() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            com.google.android.gms.internal.maps.zzaa zzaaVarS = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            c0(zzaaVarS);
        } else if (i == 2) {
            com.google.android.gms.internal.maps.zzaa zzaaVarS2 = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            j(zzaaVarS2);
        } else {
            if (i != 3) {
                return false;
            }
            com.google.android.gms.internal.maps.zzaa zzaaVarS3 = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            C(zzaaVarS3);
        }
        parcel2.writeNoException();
        return true;
    }
}
