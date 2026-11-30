package com.disney.wdpro.ma.orion.ui.hub.di;

import com.disney.wdpro.ma.orion.hub.OrionHubTabSource;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionHubModule_ProvideExperienceTabSourceFactory implements e<OrionHubTabSource> {
    private final OrionHubModule module;

    private OrionHubModule_ProvideExperienceTabSourceFactory(OrionHubModule orionHubModule) {
        this.module = orionHubModule;
    }

    public static OrionHubModule_ProvideExperienceTabSourceFactory create(OrionHubModule orionHubModule) {
        return new OrionHubModule_ProvideExperienceTabSourceFactory(orionHubModule);
    }

    public static OrionHubTabSource provideExperienceTabSource(OrionHubModule orionHubModule) {
        return (OrionHubTabSource) i.e(orionHubModule.provideExperienceTabSource());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionHubTabSource m434get() {
        return provideExperienceTabSource(this.module);
    }
}
