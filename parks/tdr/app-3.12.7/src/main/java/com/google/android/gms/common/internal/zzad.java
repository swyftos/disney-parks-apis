package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class zzad implements IGmsServiceBroker {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder f26777f;

    zzad(IBinder iBinder) {
        this.f26777f = iBinder;
    }

    @Override // com.google.android.gms.common.internal.IGmsServiceBroker
    public final void X2(IGmsCallbacks iGmsCallbacks, C2601f c2601f) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.google.android.gms.common.internal.IGmsServiceBroker");
            parcelObtain.writeStrongBinder(iGmsCallbacks != null ? iGmsCallbacks.asBinder() : null);
            if (c2601f != null) {
                parcelObtain.writeInt(1);
                a0.a(c2601f, parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            this.f26777f.transact(46, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f26777f;
    }
}
