package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f14198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1089o f14199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f14200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q0 f14201d = new q0(this, true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q0 f14202e = new q0(this, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14203f;

    r0(Context context, InterfaceC1089o interfaceC1089o, h0 h0Var, D d5, InterfaceC1093t interfaceC1093t, a0 a0Var) {
        this.f14198a = context;
        this.f14199b = interfaceC1089o;
        this.f14200c = a0Var;
    }

    static /* bridge */ /* synthetic */ D a(r0 r0Var) {
        r0Var.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ InterfaceC1093t e(r0 r0Var) {
        r0Var.getClass();
        return null;
    }

    final InterfaceC1089o d() {
        return this.f14199b;
    }

    final void f() {
        q0 q0Var = this.f14201d;
        Context context = this.f14198a;
        q0Var.c(context);
        this.f14202e.c(context);
    }

    final void g(boolean z4) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f14203f = z4;
        q0 q0Var = this.f14202e;
        Context context = this.f14198a;
        q0Var.a(context, intentFilter2);
        if (this.f14203f) {
            this.f14201d.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f14201d.a(context, intentFilter);
        }
    }
}
