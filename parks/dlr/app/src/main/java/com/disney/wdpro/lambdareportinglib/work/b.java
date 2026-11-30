package com.disney.wdpro.lambdareportinglib.work;

import com.disney.wdpro.httpclient.authentication.f;
import kotlin.coroutines.CoroutineContext;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class b implements e<a> {
    private final j<ry.a> analyticsRepositoryProvider;
    private final j<f> authenticationManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;

    private b(j<ry.a> jVar, j<CoroutineContext> jVar2, j<f> jVar3) {
        this.analyticsRepositoryProvider = jVar;
        this.coroutineContextProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static b a(j<ry.a> jVar, j<CoroutineContext> jVar2, j<f> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(ry.a aVar, CoroutineContext coroutineContext, f fVar) {
        return new a(aVar, coroutineContext, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((ry.a) this.analyticsRepositoryProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (f) this.authenticationManagerProvider.get());
    }
}
