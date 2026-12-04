package com.google.android.gms.maps.internal;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public abstract class zzbu extends com.google.android.gms.internal.maps.zzb implements zzbv {
    public zzbu() {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback");
    }

    @Override // com.google.android.gms.internal.maps.zzb
    protected final boolean G(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            Bitmap bitmap = (Bitmap) K4.a.a(parcel, Bitmap.CREATOR);
            K4.a.b(parcel);
            m3(bitmap);
        } else {
            if (i != 2) {
                return false;
            }
            IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcel.readStrongBinder());
            K4.a.b(parcel);
            f2(iObjectWrapperS);
        }
        parcel2.writeNoException();
        return true;
    }
}
