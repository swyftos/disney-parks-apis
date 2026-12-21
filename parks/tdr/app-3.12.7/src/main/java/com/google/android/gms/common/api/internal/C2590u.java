package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: renamed from: com.google.android.gms.common.api.internal.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2590u extends t0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final S.b f26542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C2575e f26543g;

    C2590u(InterfaceC2577g interfaceC2577g, C2575e c2575e, GoogleApiAvailability googleApiAvailability) {
        super(interfaceC2577g, googleApiAvailability);
        this.f26542f = new S.b();
        this.f26543g = c2575e;
        this.f26412a.a("ConnectionlessLifecycleHelper", this);
    }

    public static void u(Activity activity, C2575e c2575e, C2572b c2572b) {
        InterfaceC2577g interfaceC2577gC = LifecycleCallback.c(activity);
        C2590u c2590u = (C2590u) interfaceC2577gC.e("ConnectionlessLifecycleHelper", C2590u.class);
        if (c2590u == null) {
            c2590u = new C2590u(interfaceC2577gC, c2575e, GoogleApiAvailability.m());
        }
        C2608m.m(c2572b, "ApiKey cannot be null");
        c2590u.f26542f.add(c2572b);
        c2575e.a(c2590u);
    }

    private final void v() {
        if (this.f26542f.isEmpty()) {
            return;
        }
        this.f26543g.a(this);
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
        this.f26543g.b(this);
    }

    @Override // com.google.android.gms.common.api.internal.t0
    protected final void m(com.google.android.gms.common.b bVar, int i10) {
        this.f26543g.D(bVar, i10);
    }

    @Override // com.google.android.gms.common.api.internal.t0
    protected final void n() {
        this.f26543g.E();
    }

    final S.b t() {
        return this.f26542f;
    }
}
