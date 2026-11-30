package com.disney.wdpro.park;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes22.dex */
public final class g4 implements jm0.e<PowerManager> {
    private final jm0.j<Context> contextProvider;
    private final n1 module;

    private g4(n1 n1Var, jm0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static g4 a(n1 n1Var, jm0.j<Context> jVar) {
        return new g4(n1Var, jVar);
    }

    public static PowerManager c(n1 n1Var, Context context) {
        return (PowerManager) jm0.i.e(n1Var.R0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PowerManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
