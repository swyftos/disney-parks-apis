package com.disney.wdpro.secommerce.mvp.interactors;

import com.disney.wdpro.secommerce.SpecialEventCommerceConfiguration;
import com.disney.wdpro.secommerce.api.cms.DscribeApiClient;
import com.disney.wdpro.secommerce.ui.manager.CBCommerceSpecialEventsManager;
import com.disney.wdpro.secommerce.ui.manager.SpecialEventCommerceDataManager;
import com.disney.wdpro.secommerce.util.provider.SpecialEventCommerceResourceProvider;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class DscribeInteractorImpl_Factory implements tk0.e<DscribeInteractorImpl> {
    private final j<CBCommerceSpecialEventsManager> cbCommerceSpecialEventsManagerProvider;
    private final j<DscribeApiClient> dscribeApiClientProvider;
    private final j<SpecialEventCommerceConfiguration> specialEventCommerceConfigurationProvider;
    private final j<SpecialEventCommerceDataManager> specialEventCommerceDataManagerProvider;
    private final j<SpecialEventCommerceResourceProvider> specialEventCommerceResourceProvider;

    private DscribeInteractorImpl_Factory(j<DscribeApiClient> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<SpecialEventCommerceDataManager> jVar3, j<SpecialEventCommerceConfiguration> jVar4, j<CBCommerceSpecialEventsManager> jVar5) {
        this.dscribeApiClientProvider = jVar;
        this.specialEventCommerceResourceProvider = jVar2;
        this.specialEventCommerceDataManagerProvider = jVar3;
        this.specialEventCommerceConfigurationProvider = jVar4;
        this.cbCommerceSpecialEventsManagerProvider = jVar5;
    }

    public static DscribeInteractorImpl_Factory create(j<DscribeApiClient> jVar, j<SpecialEventCommerceResourceProvider> jVar2, j<SpecialEventCommerceDataManager> jVar3, j<SpecialEventCommerceConfiguration> jVar4, j<CBCommerceSpecialEventsManager> jVar5) {
        return new DscribeInteractorImpl_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static DscribeInteractorImpl newInstance(DscribeApiClient dscribeApiClient, SpecialEventCommerceResourceProvider specialEventCommerceResourceProvider, SpecialEventCommerceDataManager specialEventCommerceDataManager, SpecialEventCommerceConfiguration specialEventCommerceConfiguration, CBCommerceSpecialEventsManager cBCommerceSpecialEventsManager) {
        return new DscribeInteractorImpl(dscribeApiClient, specialEventCommerceResourceProvider, specialEventCommerceDataManager, specialEventCommerceConfiguration, cBCommerceSpecialEventsManager);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DscribeInteractorImpl m17get() {
        return newInstance((DscribeApiClient) this.dscribeApiClientProvider.get(), (SpecialEventCommerceResourceProvider) this.specialEventCommerceResourceProvider.get(), (SpecialEventCommerceDataManager) this.specialEventCommerceDataManagerProvider.get(), (SpecialEventCommerceConfiguration) this.specialEventCommerceConfigurationProvider.get(), (CBCommerceSpecialEventsManager) this.cbCommerceSpecialEventsManagerProvider.get());
    }
}
