package com.disney.wdpro.ma.orion.ui.hub;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.hub.OrionHubScreenContent;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionScreenContentViewModel_Factory implements tk0.e<OrionScreenContentViewModel> {
    private final j<OrionScreenContentRepository<OrionHubScreenContent>> hubContentRepositoryProvider;

    private OrionScreenContentViewModel_Factory(j<OrionScreenContentRepository<OrionHubScreenContent>> jVar) {
        this.hubContentRepositoryProvider = jVar;
    }

    public static OrionScreenContentViewModel_Factory create(j<OrionScreenContentRepository<OrionHubScreenContent>> jVar) {
        return new OrionScreenContentViewModel_Factory(jVar);
    }

    public static OrionScreenContentViewModel newInstance(OrionScreenContentRepository<OrionHubScreenContent> orionScreenContentRepository) {
        return new OrionScreenContentViewModel(orionScreenContentRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionScreenContentViewModel m431get() {
        return newInstance((OrionScreenContentRepository) this.hubContentRepositoryProvider.get());
    }
}
