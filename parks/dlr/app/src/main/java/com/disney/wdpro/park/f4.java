package com.disney.wdpro.park;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class f4 implements tk0.e<com.disney.wdpro.commons.i18n.a> {
    private final tk0.j<Context> contextProvider;
    private final n1 module;

    private f4(n1 n1Var, tk0.j<Context> jVar) {
        this.module = n1Var;
        this.contextProvider = jVar;
    }

    public static f4 a(n1 n1Var, tk0.j<Context> jVar) {
        return new f4(n1Var, jVar);
    }

    public static com.disney.wdpro.commons.i18n.a c(n1 n1Var, Context context) {
        return (com.disney.wdpro.commons.i18n.a) tk0.i.e(n1Var.Q0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.i18n.a get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
