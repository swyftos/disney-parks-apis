package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LandingMessageDA;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class WalkUpSearchModule_ProvideLandingMessageDAFactory implements e<c<?, ?>> {
    private final j<LandingMessageDA> delegateAdapterProvider;
    private final WalkUpSearchModule module;

    private WalkUpSearchModule_ProvideLandingMessageDAFactory(WalkUpSearchModule walkUpSearchModule, j<LandingMessageDA> jVar) {
        this.module = walkUpSearchModule;
        this.delegateAdapterProvider = jVar;
    }

    public static WalkUpSearchModule_ProvideLandingMessageDAFactory create(WalkUpSearchModule walkUpSearchModule, j<LandingMessageDA> jVar) {
        return new WalkUpSearchModule_ProvideLandingMessageDAFactory(walkUpSearchModule, jVar);
    }

    public static c<?, ?> provideLandingMessageDA(WalkUpSearchModule walkUpSearchModule, LandingMessageDA landingMessageDA) {
        return (c) i.e(walkUpSearchModule.provideLandingMessageDA(landingMessageDA));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public c<?, ?> m212get() {
        return provideLandingMessageDA(this.module, (LandingMessageDA) this.delegateAdapterProvider.get());
    }
}
