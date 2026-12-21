package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.internal.maps.zzl;

/* JADX INFO: renamed from: com.google.android.gms.maps.model.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C3098c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zzl f29403a;

    public C3098c(zzl zzlVar) {
        this.f29403a = (zzl) C2608m.l(zzlVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3098c)) {
            return false;
        }
        try {
            return this.f29403a.Y0(((C3098c) obj).f29403a);
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }

    public final int hashCode() {
        try {
            return this.f29403a.a();
        } catch (RemoteException e10) {
            throw new RuntimeRemoteException(e10);
        }
    }
}
