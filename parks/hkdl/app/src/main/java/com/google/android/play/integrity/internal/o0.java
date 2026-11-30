package com.google.android.play.integrity.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class o0 extends a implements q0 {
    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.integrity.protocol.IIntegrityService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.q0
    public final void C(Bundle bundle, s0 s0Var) throws RemoteException {
        Parcel parcelY = Y();
        f0.c(parcelY, bundle);
        parcelY.writeStrongBinder(s0Var);
        Z(2, parcelY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.integrity.internal.q0
    public final void c(Bundle bundle, u0 u0Var) throws RemoteException {
        Parcel parcelY = Y();
        f0.c(parcelY, bundle);
        parcelY.writeStrongBinder(u0Var);
        Z(3, parcelY);
    }
}
