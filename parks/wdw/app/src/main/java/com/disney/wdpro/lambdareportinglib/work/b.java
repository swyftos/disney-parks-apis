package com.disney.wdpro.lambdareportinglib.work;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import jm0.e;
import jm0.j;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements e<a> {
    private final j<fz.a> analyticsRepositoryProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<CoroutineContext> coroutineContextProvider;

    private b(j<fz.a> jVar, j<CoroutineContext> jVar2, j<AuthenticationManager> jVar3) {
        this.analyticsRepositoryProvider = jVar;
        this.coroutineContextProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
    }

    public static b a(j<fz.a> jVar, j<CoroutineContext> jVar2, j<AuthenticationManager> jVar3) {
        return new b(jVar, jVar2, jVar3);
    }

    public static a c(fz.a aVar, CoroutineContext coroutineContext, AuthenticationManager authenticationManager) {
        return new a(aVar, coroutineContext, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((fz.a) this.analyticsRepositoryProvider.get(), (CoroutineContext) this.coroutineContextProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
