package com.disney.wdpro.lambdareportinglib;

import android.content.Context;
import kotlinx.coroutines.p0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class b implements e<a> {
    private final j<ry.a> analyticsRepositoryProvider;
    private final j<Context> contextProvider;
    private final j<p0> coroutineScopeProvider;

    private b(j<Context> jVar, j<ry.a> jVar2, j<p0> jVar3) {
        this.contextProvider = jVar;
        this.analyticsRepositoryProvider = jVar2;
        this.coroutineScopeProvider = jVar3;
    }

    public static b a(j<Context> jVar, j<ry.a> jVar2, j<p0> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(Context context, ry.a aVar, p0 p0Var) {
        return new a(context, aVar, p0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (ry.a) this.analyticsRepositoryProvider.get(), (p0) this.coroutineScopeProvider.get());
    }
}
