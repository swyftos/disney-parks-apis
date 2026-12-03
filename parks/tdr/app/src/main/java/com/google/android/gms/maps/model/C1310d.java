package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.maps.zzo;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1310d {
    private final zzo a;

    public C1310d(zzo zzoVar) {
        this.a = (zzo) C0819m.l(zzoVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1310d)) {
            return false;
        }
        try {
            return this.a.X1(((C1310d) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int hashCode() {
        try {
            return this.a.a();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
