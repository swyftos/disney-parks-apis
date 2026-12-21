package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.common.zza;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zzae extends zza implements zzag {
    zzae(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final com.google.android.gms.common.s A3(com.google.android.gms.common.q qVar) throws RemoteException {
        Parcel parcelS = S();
        I4.a.c(parcelS, qVar);
        Parcel parcelG = G(6, parcelS);
        com.google.android.gms.common.s sVar = (com.google.android.gms.common.s) I4.a.a(parcelG, com.google.android.gms.common.s.CREATOR);
        parcelG.recycle();
        return sVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final com.google.android.gms.common.s J3(com.google.android.gms.common.q qVar) throws RemoteException {
        Parcel parcelS = S();
        I4.a.c(parcelS, qVar);
        Parcel parcelG = G(8, parcelS);
        com.google.android.gms.common.s sVar = (com.google.android.gms.common.s) I4.a.a(parcelG, com.google.android.gms.common.s.CREATOR);
        parcelG.recycle();
        return sVar;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean Q2(com.google.android.gms.common.u uVar, IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelS = S();
        I4.a.c(parcelS, uVar);
        I4.a.e(parcelS, iObjectWrapper);
        Parcel parcelG = G(5, parcelS);
        boolean zF = I4.a.f(parcelG);
        parcelG.recycle();
        return zF;
    }

    @Override // com.google.android.gms.common.internal.zzag
    public final boolean a() throws RemoteException {
        Parcel parcelG = G(7, S());
        boolean zF = I4.a.f(parcelG);
        parcelG.recycle();
        return zF;
    }
}
