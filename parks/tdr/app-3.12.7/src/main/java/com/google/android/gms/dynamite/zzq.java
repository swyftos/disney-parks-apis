package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzq extends zza implements IInterface {
    zzq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int V() throws RemoteException {
        Parcel parcelG = G(6, S());
        int i10 = parcelG.readInt();
        parcelG.recycle();
        return i10;
    }

    public final int r4(IObjectWrapper iObjectWrapper, String str, boolean z10) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z10 ? 1 : 0);
        Parcel parcelG = G(3, parcelS);
        int i10 = parcelG.readInt();
        parcelG.recycle();
        return i10;
    }

    public final int s4(IObjectWrapper iObjectWrapper, String str, boolean z10) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z10 ? 1 : 0);
        Parcel parcelG = G(5, parcelS);
        int i10 = parcelG.readInt();
        parcelG.recycle();
        return i10;
    }

    public final IObjectWrapper t4(IObjectWrapper iObjectWrapper, String str, int i10) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i10);
        Parcel parcelG = G(2, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper u4(IObjectWrapper iObjectWrapper, String str, int i10, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i10);
        I4.a.e(parcelS, iObjectWrapper2);
        Parcel parcelG = G(8, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper v4(IObjectWrapper iObjectWrapper, String str, int i10) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i10);
        Parcel parcelG = G(4, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper w4(IObjectWrapper iObjectWrapper, String str, boolean z10, long j10) throws RemoteException {
        Parcel parcelS = S();
        I4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z10 ? 1 : 0);
        parcelS.writeLong(j10);
        Parcel parcelG = G(7, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }
}
