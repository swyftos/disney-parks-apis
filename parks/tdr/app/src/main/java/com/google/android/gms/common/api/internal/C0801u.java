package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C0801u extends t0 {
    private final S.b f;
    private final C0786e g;

    C0801u(InterfaceC0788g interfaceC0788g, C0786e c0786e, GoogleApiAvailability googleApiAvailability) {
        super(interfaceC0788g, googleApiAvailability);
        this.f = new S.b();
        this.g = c0786e;
        this.a.b("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C0786e c0786e, C0783b c0783b) {
        InterfaceC0788g interfaceC0788gC = LifecycleCallback.c(activity);
        C0801u c0801u = (C0801u) interfaceC0788gC.c("ConnectionlessLifecycleHelper", C0801u.class);
        if (c0801u == null) {
            c0801u = new C0801u(interfaceC0788gC, c0786e, GoogleApiAvailability.m());
        }
        C0819m.m(c0783b, "ApiKey cannot be null");
        c0801u.f.add(c0783b);
        c0786e.a(c0801u);
    }

    private final void v() {
        if (this.f.isEmpty()) {
            return;
        }
        this.g.a(this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        super.h();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.t0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        v();
    }

    @Override // com.google.android.gms.common.api.internal.t0, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        this.g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.t0
    protected final void m(com.google.android.gms.common.b bVar, int i) {
        this.g.D(bVar, i);
    }

    @Override // com.google.android.gms.common.api.internal.t0
    protected final void n() {
        this.g.E();
    }

    final S.b t() {
        return this.f;
    }
}
