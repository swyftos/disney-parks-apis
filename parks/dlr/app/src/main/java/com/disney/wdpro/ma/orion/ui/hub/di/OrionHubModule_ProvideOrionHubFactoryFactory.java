package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.orion.hub.OrionHubFactory;
import com.disney.wdpro.ma.orion.ui.hub.OrionDefaultHubFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideOrionHubFactoryFactory implements e<OrionHubFactory> {
    private final j<OrionDefaultHubFactory> defaultHubFactoryProvider;
    private final OrionHubModule module;

    private OrionHubModule_ProvideOrionHubFactoryFactory(OrionHubModule orionHubModule, j<OrionDefaultHubFactory> jVar) {
        this.module = orionHubModule;
        this.defaultHubFactoryProvider = jVar;
    }

    public static OrionHubModule_ProvideOrionHubFactoryFactory create(OrionHubModule orionHubModule, j<OrionDefaultHubFactory> jVar) {
        return new OrionHubModule_ProvideOrionHubFactoryFactory(orionHubModule, jVar);
    }

    public static OrionHubFactory provideOrionHubFactory(OrionHubModule orionHubModule, OrionDefaultHubFactory orionDefaultHubFactory) {
        return (OrionHubFactory) i.e(orionHubModule.provideOrionHubFactory(orionDefaultHubFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubFactory m438get() {
        return provideOrionHubFactory(this.module, (OrionDefaultHubFactory) this.defaultHubFactoryProvider.get());
    }
}
