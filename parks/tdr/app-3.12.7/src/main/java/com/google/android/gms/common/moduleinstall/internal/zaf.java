package com.google.android.gms.common.moduleinstall.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class zaf extends com.google.android.gms.internal.base.zaa implements IInterface {
    zaf(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.moduleinstall.internal.IModuleInstallService");
    }

    public final void r4(zae zaeVar, a aVar) throws RemoteException {
        Parcel parcelG = G();
        G4.a.d(parcelG, zaeVar);
        G4.a.c(parcelG, aVar);
        S(1, parcelG);
    }

    public final void s4(zae zaeVar, a aVar, zah zahVar) throws RemoteException {
        Parcel parcelG = G();
        G4.a.d(parcelG, zaeVar);
        G4.a.c(parcelG, aVar);
        G4.a.d(parcelG, zahVar);
        S(2, parcelG);
    }

    public final void t4(IStatusCallback iStatusCallback, zah zahVar) throws RemoteException {
        Parcel parcelG = G();
        G4.a.d(parcelG, iStatusCallback);
        G4.a.d(parcelG, zahVar);
        S(6, parcelG);
    }
}
