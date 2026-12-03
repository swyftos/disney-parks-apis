package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.common.zzb;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzac extends zzb implements IGmsCallbacks {
    public zzac() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.internal.common.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            int i3 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) J4.a.a(parcel, Bundle.CREATOR);
            J4.a.b(parcel);
            h1(i3, strongBinder, bundle);
        } else if (i == 2) {
            int i4 = parcel.readInt();
            Bundle bundle2 = (Bundle) J4.a.a(parcel, Bundle.CREATOR);
            J4.a.b(parcel);
            n3(i4, bundle2);
        } else {
            if (i != 3) {
                return false;
            }
            int i9 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            X x = (X) J4.a.a(parcel, X.CREATOR);
            J4.a.b(parcel);
            l4(i9, strongBinder2, x);
        }
        parcel2.writeNoException();
        return true;
    }
}
