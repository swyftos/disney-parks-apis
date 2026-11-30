package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class j0 extends a implements l0 {
    j0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void c(Bundle bundle, u0 u0Var) throws RemoteException {
        Parcel parcelB = B();
        f0.c(parcelB, bundle);
        parcelB.writeStrongBinder(u0Var);
        C(6, parcelB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void l(Bundle bundle, n0 n0Var) throws RemoteException {
        Parcel parcelB = B();
        f0.c(parcelB, bundle);
        parcelB.writeStrongBinder(n0Var);
        C(2, parcelB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.l0
    public final void n(Bundle bundle, n0 n0Var) throws RemoteException {
        Parcel parcelB = B();
        f0.c(parcelB, bundle);
        parcelB.writeStrongBinder(n0Var);
        C(3, parcelB);
    }
}
