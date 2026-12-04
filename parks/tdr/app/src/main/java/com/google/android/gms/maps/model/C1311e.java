package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.internal.maps.zzr;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1311e {
    private final zzr a;
    private final w b;

    public C1311e(zzr zzrVar) {
        w wVar = w.a;
        this.a = (zzr) C0819m.m(zzrVar, "delegate");
        this.b = (w) C0819m.m(wVar, "shim");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1311e)) {
            return false;
        }
        try {
            return this.a.z2(((C1311e) obj).a);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public int hashCode() {
        try {
            return this.a.f();
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
