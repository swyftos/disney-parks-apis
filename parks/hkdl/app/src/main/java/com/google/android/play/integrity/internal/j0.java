package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class j0 extends a implements l0 {
    j0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void c(Bundle bundle, u0 u0Var) throws RemoteException {
        Parcel parcelY = Y();
        f0.c(parcelY, bundle);
        parcelY.writeStrongBinder(u0Var);
        Z(6, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void u(Bundle bundle, n0 n0Var) throws RemoteException {
        Parcel parcelY = Y();
        f0.c(parcelY, bundle);
        parcelY.writeStrongBinder(n0Var);
        Z(2, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void x(Bundle bundle, n0 n0Var) throws RemoteException {
        Parcel parcelY = Y();
        f0.c(parcelY, bundle);
        parcelY.writeStrongBinder(n0Var);
        Z(3, parcelY);
    }
}
