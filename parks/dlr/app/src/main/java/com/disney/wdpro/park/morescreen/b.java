package com.disney.wdpro.park.morescreen;

import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.bottombar.i0;
import kotlinx.coroutines.l0;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class b implements tk0.e<a> {
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<u> badgeCounterViewModelProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<e> photoPassManagerProvider;

    private b(j<e> jVar, j<u> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<i0> jVar4, j<l0> jVar5) {
        this.photoPassManagerProvider = jVar;
        this.badgeCounterViewModelProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.navigationBarStrategyProvider = jVar4;
        this.ioDispatcherProvider = jVar5;
    }

    public static b a(j<e> jVar, j<u> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<i0> jVar4, j<l0> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(e eVar, u uVar, com.disney.wdpro.httpclient.authentication.f fVar, i0 i0Var, l0 l0Var) {
        return new a(eVar, uVar, fVar, i0Var, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((e) this.photoPassManagerProvider.get(), (u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get(), (i0) this.navigationBarStrategyProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
