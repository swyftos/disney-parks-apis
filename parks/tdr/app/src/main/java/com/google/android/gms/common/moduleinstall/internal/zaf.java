package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void r4(zae zaeVar, a aVar) throws RemoteException {
        Parcel parcelG = G();
        H4.a.d(parcelG, zaeVar);
        H4.a.c(parcelG, aVar);
        S(1, parcelG);
    }

    public final void s4(zae zaeVar, a aVar, zah zahVar) throws RemoteException {
        Parcel parcelG = G();
        H4.a.d(parcelG, zaeVar);
        H4.a.c(parcelG, aVar);
        H4.a.d(parcelG, zahVar);
        S(2, parcelG);
    }

    public final void t4(IStatusCallback iStatusCallback, zah zahVar) throws RemoteException {
        Parcel parcelG = G();
        H4.a.d(parcelG, iStatusCallback);
        H4.a.d(parcelG, zahVar);
        S(6, parcelG);
    }
}
