package com.snap.camerakit.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jr extends BroadcastReceiver {
    public final /* synthetic */ z40 a;
    public final /* synthetic */ rd0 b;
    public final /* synthetic */ r8 c;

    public jr(z40 z40Var, rd0 rd0Var, r8 r8Var) {
        this.a = z40Var;
        this.b = rd0Var;
        this.c = r8Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        vc0.j(context, "context");
        vc0.j(intent, "intent");
        z40 z40Var = this.a;
        fk1 fk1Var = this.b.d;
        fk1Var.getClass();
        ep4 ep4VarU = new ga1(new rq0(fk1Var), null).u(new wg(this.c, context));
        kr5 kr5Var = new kr5();
        ep4VarU.m(kr5Var);
        d04.b(z40Var.a, kr5Var);
    }
}
