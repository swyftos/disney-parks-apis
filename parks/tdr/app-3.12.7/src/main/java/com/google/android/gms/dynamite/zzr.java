package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzr extends zza implements IInterface {
    zzr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final IObjectWrapper V(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i10);
        I4.a.e(parcelS, iObjectWrapper2);
        Parcel parcelG = G(2, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper r4(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i10);
        I4.a.e(parcelS, iObjectWrapper2);
        Parcel parcelG = G(3, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }
}
