package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.maps.zzo;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3099d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzo f29404a;

    public C3099d(zzo zzoVar) {
        this.f29404a = (zzo) C2608m.l(zzoVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3099d)) {
            return false;
        }
        try {
            return this.f29404a.X1(((C3099d) obj).f29404a);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public int hashCode() {
        try {
            return this.f29404a.a();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
