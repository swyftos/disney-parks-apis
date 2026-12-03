package com.google.android.gms.location;

import Q4.C0750a;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.identity.C0839i;
import com.google.android.gms.internal.identity.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzs extends zzb implements zzt {
    public zzs() {
        super("com.google.android.gms.location.IDeviceOrientationListener");
    }

    @Override // com.google.android.gms.internal.identity.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        C0750a c0750a = (C0750a) C0839i.a(parcel, C0750a.CREATOR);
        C0839i.d(parcel);
        a3(c0750a);
        return true;
    }
}
