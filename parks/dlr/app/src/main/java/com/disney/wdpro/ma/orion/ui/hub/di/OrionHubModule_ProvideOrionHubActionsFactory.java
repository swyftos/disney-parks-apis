package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.orion.hub.OrionHubActions;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideOrionHubActionsFactory implements e<OrionHubActions> {
    private final OrionHubModule module;

    private OrionHubModule_ProvideOrionHubActionsFactory(OrionHubModule orionHubModule) {
        this.module = orionHubModule;
    }

    public static OrionHubModule_ProvideOrionHubActionsFactory create(OrionHubModule orionHubModule) {
        return new OrionHubModule_ProvideOrionHubActionsFactory(orionHubModule);
    }

    public static OrionHubActions provideOrionHubActions(OrionHubModule orionHubModule) {
        return (OrionHubActions) i.e(orionHubModule.provideOrionHubActions());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubActions m437get() {
        return provideOrionHubActions(this.module);
    }
}
