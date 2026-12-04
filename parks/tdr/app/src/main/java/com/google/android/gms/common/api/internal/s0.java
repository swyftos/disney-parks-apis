package com.google.android.gms.common.api.internal;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.C0819m;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class s0 implements Runnable {
    private final q0 a;
    final /* synthetic */ t0 b;

    s0(t0 t0Var, q0 q0Var) {
        this.b = t0Var;
        this.a = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b) {
            com.google.android.gms.common.b bVarB = this.a.b();
            if (bVarB.Z()) {
                t0 t0Var = this.b;
                t0Var.a.startActivityForResult(GoogleApiActivity.a(t0Var.b(), (PendingIntent) C0819m.l(bVarB.Y()), this.a.a(), false), 1);
                return;
            }
            t0 t0Var2 = this.b;
            if (t0Var2.e.b(t0Var2.b(), bVarB.h(), null) != null) {
                t0 t0Var3 = this.b;
                t0Var3.e.v(t0Var3.b(), t0Var3.a, bVarB.h(), 2, this.b);
                return;
            }
            if (bVarB.h() != 18) {
                this.b.l(bVarB, this.a.a());
                return;
            }
            t0 t0Var4 = this.b;
            Dialog dialogQ = t0Var4.e.q(t0Var4.b(), t0Var4);
            t0 t0Var5 = this.b;
            t0Var5.e.r(t0Var5.b().getApplicationContext(), new r0(this, dialogQ));
        }
    }
}
