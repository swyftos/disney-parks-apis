package com.disney.wdpro.eservices_ui.commons.manager.impl;

import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClient;
import com.disney.wdpro.eservices_ui.commons.config.ResortDatabase;
import com.disney.wdpro.eservices_ui.commons.domain.AccessManager;
import com.disney.wdpro.eservices_ui.commons.utils.Executor;
import com.disney.wdpro.eservices_ui.commons.utils.ResortConfigurationHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortStaticContentRepositoryImpl_Factory implements e<ResortStaticContentRepositoryImpl> {
    private final j<AccessManager> accessManagerProvider;
    private final j<Executor> executorProvider;
    private final j<ResortCardsApiClient> resortCardsApiClientProvider;
    private final j<ResortConfigurationHelper> resortConfigurationHelperProvider;
    private final j<ResortDatabase> resortDatabaseProvider;

    private ResortStaticContentRepositoryImpl_Factory(j<ResortDatabase> jVar, j<ResortCardsApiClient> jVar2, j<AccessManager> jVar3, j<ResortConfigurationHelper> jVar4, j<Executor> jVar5) {
        this.resortDatabaseProvider = jVar;
        this.resortCardsApiClientProvider = jVar2;
        this.accessManagerProvider = jVar3;
        this.resortConfigurationHelperProvider = jVar4;
        this.executorProvider = jVar5;
    }

    public static ResortStaticContentRepositoryImpl_Factory create(j<ResortDatabase> jVar, j<ResortCardsApiClient> jVar2, j<AccessManager> jVar3, j<ResortConfigurationHelper> jVar4, j<Executor> jVar5) {
        return new ResortStaticContentRepositoryImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static ResortStaticContentRepositoryImpl newInstance(ResortDatabase resortDatabase, ResortCardsApiClient resortCardsApiClient, AccessManager accessManager, ResortConfigurationHelper resortConfigurationHelper, Executor executor) {
        return new ResortStaticContentRepositoryImpl(resortDatabase, resortCardsApiClient, accessManager, resortConfigurationHelper, executor);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ResortStaticContentRepositoryImpl m40get() {
        return newInstance((ResortDatabase) this.resortDatabaseProvider.get(), (ResortCardsApiClient) this.resortCardsApiClientProvider.get(), (AccessManager) this.accessManagerProvider.get(), (ResortConfigurationHelper) this.resortConfigurationHelperProvider.get(), (Executor) this.executorProvider.get());
    }
}
