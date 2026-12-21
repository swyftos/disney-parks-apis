package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f23676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC2505o f23677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f23678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q0 f23679d = new q0(this, true);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q0 f23680e = new q0(this, false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23681f;

    r0(Context context, InterfaceC2505o interfaceC2505o, h0 h0Var, D d10, InterfaceC2509t interfaceC2509t, a0 a0Var) {
        this.f23676a = context;
        this.f23677b = interfaceC2505o;
        this.f23678c = a0Var;
    }

    static /* bridge */ /* synthetic */ D a(r0 r0Var) {
        r0Var.getClass();
        return null;
    }

    static /* bridge */ /* synthetic */ InterfaceC2509t e(r0 r0Var) {
        r0Var.getClass();
        return null;
    }

    final InterfaceC2505o d() {
        return this.f23677b;
    }

    final void f() {
        q0 q0Var = this.f23679d;
        Context context = this.f23676a;
        q0Var.c(context);
        this.f23680e.c(context);
    }

    final void g(boolean z10) {
        IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.f23681f = z10;
        q0 q0Var = this.f23680e;
        Context context = this.f23676a;
        q0Var.a(context, intentFilter2);
        if (this.f23681f) {
            this.f23679d.b(context, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST");
        } else {
            this.f23679d.a(context, intentFilter);
        }
    }
}
