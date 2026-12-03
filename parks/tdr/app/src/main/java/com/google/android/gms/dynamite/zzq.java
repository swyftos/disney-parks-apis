package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zzq extends zza implements IInterface {
    zzq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int V() throws RemoteException {
        Parcel parcelG = G(6, S());
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    public final int r4(IObjectWrapper iObjectWrapper, String str, boolean z) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z ? 1 : 0);
        Parcel parcelG = G(3, parcelS);
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    public final int s4(IObjectWrapper iObjectWrapper, String str, boolean z) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z ? 1 : 0);
        Parcel parcelG = G(5, parcelS);
        int i = parcelG.readInt();
        parcelG.recycle();
        return i;
    }

    public final IObjectWrapper t4(IObjectWrapper iObjectWrapper, String str, int i) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i);
        Parcel parcelG = G(2, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper u4(IObjectWrapper iObjectWrapper, String str, int i, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i);
        J4.a.e(parcelS, iObjectWrapper2);
        Parcel parcelG = G(8, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper v4(IObjectWrapper iObjectWrapper, String str, int i) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(i);
        Parcel parcelG = G(4, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }

    public final IObjectWrapper w4(IObjectWrapper iObjectWrapper, String str, boolean z, long j) throws RemoteException {
        Parcel parcelS = S();
        J4.a.e(parcelS, iObjectWrapper);
        parcelS.writeString(str);
        parcelS.writeInt(z ? 1 : 0);
        parcelS.writeLong(j);
        Parcel parcelG = G(7, parcelS);
        IObjectWrapper iObjectWrapperS = IObjectWrapper.Stub.S(parcelG.readStrongBinder());
        parcelG.recycle();
        return iObjectWrapperS;
    }
}
