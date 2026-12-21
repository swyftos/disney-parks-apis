package com.google.android.gms.location;

import P4.C1675a;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.identity.C2628i;
import com.google.android.gms.internal.identity.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.IDeviceOrientationListener");
    }

    @Override // com.google.android.gms.internal.identity.zzb
    protected final boolean G(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
        if (i10 != 1) {
            return false;
        }
        C1675a c1675a = (C1675a) C2628i.a(parcel, C1675a.CREATOR);
        C2628i.d(parcel);
        M3(c1675a);
        return true;
    }
}
