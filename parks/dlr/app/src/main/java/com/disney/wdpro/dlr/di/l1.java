package com.disney.wdpro.dlr.di;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class l1 implements tk0.e<com.disney.wdpro.park.braze.c> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.braze.b> environmentProvider;
    private final a1 module;

    private l1(a1 a1Var, tk0.j<com.disney.wdpro.park.braze.b> jVar, tk0.j<Context> jVar2) {
        this.module = a1Var;
        this.environmentProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static l1 a(a1 a1Var, tk0.j<com.disney.wdpro.park.braze.b> jVar, tk0.j<Context> jVar2) {
        return new l1(a1Var, jVar, jVar2);
    }

    public static com.disney.wdpro.park.braze.c c(a1 a1Var, com.disney.wdpro.park.braze.b bVar, Context context) {
        return (com.disney.wdpro.park.braze.c) tk0.i.e(a1Var.m(bVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.braze.c get() {
        return c(this.module, (com.disney.wdpro.park.braze.b) this.environmentProvider.get(), (Context) this.contextProvider.get());
    }
}
