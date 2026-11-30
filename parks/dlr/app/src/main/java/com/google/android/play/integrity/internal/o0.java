package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class o0 extends a implements q0 {
    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.q0
    public final void c(Bundle bundle, u0 u0Var) throws RemoteException {
        Parcel parcelB = B();
        f0.c(parcelB, bundle);
        parcelB.writeStrongBinder(u0Var);
        C(3, parcelB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.q0
    public final void p(Bundle bundle, s0 s0Var) throws RemoteException {
        Parcel parcelB = B();
        f0.c(parcelB, bundle);
        parcelB.writeStrongBinder(s0Var);
        C(2, parcelB);
    }
}
