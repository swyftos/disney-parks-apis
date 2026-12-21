package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class zaa implements IInterface {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final IBinder f26879f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f26880g;

    protected zaa(IBinder iBinder, String str) {
        this.f26879f = iBinder;
        this.f26880g = str;
    }

    protected final Parcel G() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f26880g);
        return parcelObtain;
    }

    protected final void S(int i10, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f26879f.transact(i10, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void V(int i10, Parcel parcel) throws RemoteException {
        try {
            this.f26879f.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f26879f;
    }
}
