package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class zzad implements IGmsServiceBroker {
    private final IBinder f;

    zzad(IBinder iBinder) {
        this.f = iBinder;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void W2(IGmsCallbacks iGmsCallbacks, C0812f c0812f) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(iGmsCallbacks != null ? iGmsCallbacks.asBinder() : null);
            if (c0812f != null) {
                parcelObtain.writeInt(1);
                a0.a(c0812f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f;
    }
}
