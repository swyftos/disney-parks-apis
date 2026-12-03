package com.google.android.gms.internal.identity;

import X4.C0767k;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C0789h;
import com.google.android.gms.common.api.internal.InterfaceC0795n;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0834d implements InterfaceC0795n, InterfaceC0850u {
    private final InterfaceC0833c a;
    private C0789h b;
    private boolean c = true;
    final /* synthetic */ C0835e d;

    C0834d(C0835e c0835e, C0789h c0789h, InterfaceC0833c interfaceC0833c) {
        this.d = c0835e;
        this.b = c0789h;
        this.a = interfaceC0833c;
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC0795n
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) throws RemoteException {
        C0789h.a aVarB;
        boolean z;
        A a = (A) obj;
        C0767k c0767k = (C0767k) obj2;
        synchronized (this) {
            aVarB = this.b.b();
            z = this.c;
            this.b.a();
        }
        if (aVarB == null) {
            c0767k.c(Boolean.FALSE);
        } else {
            this.a.a(a, aVarB, z, c0767k);
        }
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC0850u
    public final synchronized void b(C0789h c0789h) {
        C0789h c0789h2 = this.b;
        if (c0789h2 != c0789h) {
            c0789h2.a();
            this.b = c0789h;
        }
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC0850u
    public final void c() {
        C0789h.a<?> aVarB;
        synchronized (this) {
            this.c = false;
            aVarB = this.b.b();
        }
        if (aVarB != null) {
            this.d.n(aVarB, 2441);
        }
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC0850u
    public final synchronized C0789h zza() {
        return this.b;
    }
}
