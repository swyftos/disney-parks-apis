package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.ma.das.api.DasApi;

/* JADX INFO: loaded from: classes32.dex */
public final class s3 implements jm0.e<lp.a> {
    private final jm0.j<DasApi> dasApiProvider;
    private final jm0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final k3 module;

    private s3(k3 k3Var, jm0.j<DasApi> jVar, jm0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = k3Var;
        this.dasApiProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static s3 a(k3 k3Var, jm0.j<DasApi> jVar, jm0.j<kotlinx.coroutines.l0> jVar2) {
        return new s3(k3Var, jVar, jVar2);
    }

    public static lp.a c(k3 k3Var, DasApi dasApi, kotlinx.coroutines.l0 l0Var) {
        return (lp.a) jm0.i.e(k3Var.l(dasApi, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public lp.a get() {
        return c(this.module, (DasApi) this.dasApiProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
