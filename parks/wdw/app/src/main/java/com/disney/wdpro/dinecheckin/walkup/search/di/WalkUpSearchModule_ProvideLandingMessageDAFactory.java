package com.disney.wdpro.dinecheckin.walkup.search.di;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LandingMessageDA;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes36.dex */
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
