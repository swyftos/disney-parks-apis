package com.disney.wdpro.ma.orion.domain.repositories.tipboard.di;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionFacilityStatusWaitTimeProvider;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes10.dex */
public final class OrionWaitTimeProviderModule_ProvidesWaitTimeProviderFactory implements e<OrionWaitTimeProvider> {
    private final j<OrionFacilityStatusWaitTimeProvider> implProvider;
    private final OrionWaitTimeProviderModule module;

    private OrionWaitTimeProviderModule_ProvidesWaitTimeProviderFactory(OrionWaitTimeProviderModule orionWaitTimeProviderModule, j<OrionFacilityStatusWaitTimeProvider> jVar) {
        this.module = orionWaitTimeProviderModule;
        this.implProvider = jVar;
    }

    public static OrionWaitTimeProviderModule_ProvidesWaitTimeProviderFactory create(OrionWaitTimeProviderModule orionWaitTimeProviderModule, j<OrionFacilityStatusWaitTimeProvider> jVar) {
        return new OrionWaitTimeProviderModule_ProvidesWaitTimeProviderFactory(orionWaitTimeProviderModule, jVar);
    }

    public static OrionWaitTimeProvider providesWaitTimeProvider(OrionWaitTimeProviderModule orionWaitTimeProviderModule, OrionFacilityStatusWaitTimeProvider orionFacilityStatusWaitTimeProvider) {
        return (OrionWaitTimeProvider) i.e(orionWaitTimeProviderModule.providesWaitTimeProvider(orionFacilityStatusWaitTimeProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionWaitTimeProvider m103get() {
        return providesWaitTimeProvider(this.module, (OrionFacilityStatusWaitTimeProvider) this.implProvider.get());
    }
}
