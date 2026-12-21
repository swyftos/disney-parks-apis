package com.google.ar.core.dependencies;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: IInstallService.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class f extends c implements h {
    f(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.install.protocol.IInstallService");
    }

    @Override // com.google.ar.core.dependencies.h
    public final void d(String str, List list, Bundle bundle, j jVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeTypedList(list);
        e.b(parcelA, bundle);
        e.c(parcelA, jVar);
        c(1, parcelA);
    }

    @Override // com.google.ar.core.dependencies.h
    public final void e(String str, Bundle bundle, j jVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        e.b(parcelA, bundle);
        e.c(parcelA, jVar);
        c(2, parcelA);
    }
}
