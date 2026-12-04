package com.google.android.gms.maps.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzh extends com.google.android.gms.internal.maps.zzb implements zzi {
    public zzh() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            com.google.android.gms.internal.maps.zzaa zzaaVarS = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            IObjectWrapper iObjectWrapperC = C(zzaaVarS);
            parcel2.writeNoException();
            K4.a.f(parcel2, iObjectWrapperC);
        } else {
            if (i != 2) {
                return false;
            }
            com.google.android.gms.internal.maps.zzaa zzaaVarS2 = com.google.android.gms.internal.maps.zzz.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            IObjectWrapper iObjectWrapperJ = j(zzaaVarS2);
            parcel2.writeNoException();
            K4.a.f(parcel2, iObjectWrapperJ);
        }
        return true;
    }
}
