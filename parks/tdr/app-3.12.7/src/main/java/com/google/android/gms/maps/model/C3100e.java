package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.maps.zzr;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3100e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzr f29405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f29406b;

    public C3100e(zzr zzrVar) {
        w wVar = w.f29453a;
        this.f29405a = (zzr) C2608m.m(zzrVar, "delegate");
        this.f29406b = (w) C2608m.m(wVar, "shim");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C3100e)) {
            return false;
        }
        try {
            return this.f29405a.B2(((C3100e) obj).f29405a);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public int hashCode() {
        try {
            return this.f29405a.f();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
