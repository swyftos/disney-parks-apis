package com.disney.wdpro.ma.orion.domain.repositories.common.di;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionCommonContentRepositoryImpl;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionCommonRepositoryModule_ProvideCommonRepositoryFactory implements e<OrionCommonContentRepository> {
    private final OrionCommonRepositoryModule module;
    private final j<OrionCommonContentRepositoryImpl> orionCommonRepositoryProvider;

    private OrionCommonRepositoryModule_ProvideCommonRepositoryFactory(OrionCommonRepositoryModule orionCommonRepositoryModule, j<OrionCommonContentRepositoryImpl> jVar) {
        this.module = orionCommonRepositoryModule;
        this.orionCommonRepositoryProvider = jVar;
    }

    public static OrionCommonRepositoryModule_ProvideCommonRepositoryFactory create(OrionCommonRepositoryModule orionCommonRepositoryModule, j<OrionCommonContentRepositoryImpl> jVar) {
        return new OrionCommonRepositoryModule_ProvideCommonRepositoryFactory(orionCommonRepositoryModule, jVar);
    }

    public static OrionCommonContentRepository provideCommonRepository(OrionCommonRepositoryModule orionCommonRepositoryModule, OrionCommonContentRepositoryImpl orionCommonContentRepositoryImpl) {
        return (OrionCommonContentRepository) i.e(orionCommonRepositoryModule.provideCommonRepository(orionCommonContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionCommonContentRepository m17get() {
        return provideCommonRepository(this.module, (OrionCommonContentRepositoryImpl) this.orionCommonRepositoryProvider.get());
    }
}
