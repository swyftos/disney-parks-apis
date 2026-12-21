package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzav extends com.google.android.gms.internal.maps.zzb implements zzaw {
    public zzav() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 == 1) {
            com.google.android.gms.internal.maps.zzaa zzaaVarS = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            J4.a.b(parcel);
            c0(zzaaVarS);
        } else if (i10 == 2) {
            com.google.android.gms.internal.maps.zzaa zzaaVarS2 = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            J4.a.b(parcel);
            j(zzaaVarS2);
        } else {
            if (i10 != 3) {
                return false;
            }
            com.google.android.gms.internal.maps.zzaa zzaaVarS3 = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            J4.a.b(parcel);
            C(zzaaVarS3);
        }
        parcel2.writeNoException();
        return true;
    }
}
