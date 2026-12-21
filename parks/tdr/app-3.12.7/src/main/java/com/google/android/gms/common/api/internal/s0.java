package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.C2608m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class s0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f26534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ t0 f26535b;

    s0(t0 t0Var, q0 q0Var) {
        this.f26535b = t0Var;
        this.f26534a = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f26535b.f26538b) {
            com.google.android.gms.common.b bVarB = this.f26534a.b();
            if (bVarB.Z()) {
                t0 t0Var = this.f26535b;
                t0Var.f26412a.startActivityForResult(GoogleApiActivity.a(t0Var.b(), (PendingIntent) C2608m.l(bVarB.Y()), this.f26534a.a(), false), 1);
                return;
            }
            t0 t0Var2 = this.f26535b;
            if (t0Var2.f26541e.b(t0Var2.b(), bVarB.h(), null) != null) {
                t0 t0Var3 = this.f26535b;
                t0Var3.f26541e.v(t0Var3.b(), t0Var3.f26412a, bVarB.h(), 2, this.f26535b);
                return;
            }
            if (bVarB.h() != 18) {
                this.f26535b.l(bVarB, this.f26534a.a());
                return;
            }
            t0 t0Var4 = this.f26535b;
            Dialog dialogQ = t0Var4.f26541e.q(t0Var4.b(), t0Var4);
            t0 t0Var5 = this.f26535b;
            t0Var5.f26541e.r(t0Var5.b().getApplicationContext(), new r0(this, dialogQ));
        }
    }
}
