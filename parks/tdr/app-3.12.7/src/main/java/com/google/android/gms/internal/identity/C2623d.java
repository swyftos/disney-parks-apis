package com.google.android.gms.internal.identity;

import W4.C2003k;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.C2578h;
import com.google.android.gms.common.api.internal.InterfaceC2584n;

/* JADX INFO: renamed from: com.google.android.gms.internal.location.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2623d implements InterfaceC2584n, InterfaceC2639u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2622c f26936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2578h f26937b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26938c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C2624e f26939d;

    C2623d(C2624e c2624e, C2578h c2578h, InterfaceC2622c interfaceC2622c) {
        this.f26939d = c2624e;
        this.f26937b = c2578h;
        this.f26936a = interfaceC2622c;
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC2639u
    public final synchronized void a(C2578h c2578h) {
        C2578h c2578h2 = this.f26937b;
        if (c2578h2 != c2578h) {
            c2578h2.a();
            this.f26937b = c2578h;
        }
    }

    @Override // com.google.android.gms.common.api.internal.InterfaceC2584n
    public final /* bridge */ /* synthetic */ void b(Object obj, Object obj2) throws RemoteException {
        C2578h.a aVarB;
        boolean z10;
        A a10 = (A) obj;
        C2003k c2003k = (C2003k) obj2;
        synchronized (this) {
            aVarB = this.f26937b.b();
            z10 = this.f26938c;
            this.f26937b.a();
        }
        if (aVarB == null) {
            c2003k.c(Boolean.FALSE);
        } else {
            this.f26936a.a(a10, aVarB, z10, c2003k);
        }
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC2639u
    public final void c() {
        C2578h.a<?> aVarB;
        synchronized (this) {
            this.f26938c = false;
            aVarB = this.f26937b.b();
        }
        if (aVarB != null) {
            this.f26939d.n(aVarB, 2441);
        }
    }

    @Override // com.google.android.gms.internal.identity.InterfaceC2639u
    public final synchronized C2578h zza() {
        return this.f26937b;
    }
}
