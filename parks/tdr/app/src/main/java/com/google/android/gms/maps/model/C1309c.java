package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.maps.zzl;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1309c {
    private final zzl a;

    public C1309c(zzl zzlVar) {
        this.a = (zzl) C0819m.l(zzlVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1309c)) {
            return false;
        }
        try {
            return this.a.Z0(((C1309c) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final int hashCode() {
        try {
            return this.a.a();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
