package com.disney.wdpro.support.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.support.bottombar.i0;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public final class a0 implements jm0.e<r1> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<com.disney.wdpro.support.badging.u> badgeCounterViewModelProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.x> configSourceProvider;
    private final jm0.j<List<com.disney.wdpro.support.bottombar.k>> itemsProvider;
    private final z module;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final jm0.j<i0> strategyProvider;

    private a0(z zVar, jm0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.support.badging.u> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4, jm0.j<i0> jVar5, jm0.j<com.disney.wdpro.support.bottombar.x> jVar6) {
        this.module = zVar;
        this.itemsProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.badgeCounterViewModelProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
        this.strategyProvider = jVar5;
        this.configSourceProvider = jVar6;
    }

    public static a0 a(z zVar, jm0.j<List<com.disney.wdpro.support.bottombar.k>> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<com.disney.wdpro.support.badging.u> jVar3, jm0.j<com.disney.wdpro.commons.n> jVar4, jm0.j<i0> jVar5, jm0.j<com.disney.wdpro.support.bottombar.x> jVar6) {
        return new a0(zVar, jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static r1 c(z zVar, List<com.disney.wdpro.support.bottombar.k> list, com.disney.wdpro.analytics.k kVar, com.disney.wdpro.support.badging.u uVar, com.disney.wdpro.commons.n nVar, i0 i0Var, com.disney.wdpro.support.bottombar.x xVar) {
        return (r1) jm0.i.e(zVar.a(list, kVar, uVar, nVar, i0Var, xVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (List) this.itemsProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get(), (com.disney.wdpro.support.badging.u) this.badgeCounterViewModelProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (i0) this.strategyProvider.get(), (com.disney.wdpro.support.bottombar.x) this.configSourceProvider.get());
    }
}
