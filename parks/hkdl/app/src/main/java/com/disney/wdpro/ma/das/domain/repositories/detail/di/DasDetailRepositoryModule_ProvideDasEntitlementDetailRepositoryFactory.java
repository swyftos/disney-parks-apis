package com.disney.wdpro.ma.das.domain.repositories.detail.di;

import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.detail.DasEntitlementDetailRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasDetailRepositoryModule_ProvideDasEntitlementDetailRepositoryFactory implements e<DasEntitlementDetailRepository> {
    private final j<DasEntitlementDetailRepositoryImpl> dasEntitlementDetailRepositoryImplProvider;
    private final DasDetailRepositoryModule module;

    private DasDetailRepositoryModule_ProvideDasEntitlementDetailRepositoryFactory(DasDetailRepositoryModule dasDetailRepositoryModule, j<DasEntitlementDetailRepositoryImpl> jVar) {
        this.module = dasDetailRepositoryModule;
        this.dasEntitlementDetailRepositoryImplProvider = jVar;
    }

    public static DasDetailRepositoryModule_ProvideDasEntitlementDetailRepositoryFactory create(DasDetailRepositoryModule dasDetailRepositoryModule, j<DasEntitlementDetailRepositoryImpl> jVar) {
        return new DasDetailRepositoryModule_ProvideDasEntitlementDetailRepositoryFactory(dasDetailRepositoryModule, jVar);
    }

    public static DasEntitlementDetailRepository provideDasEntitlementDetailRepository(DasDetailRepositoryModule dasDetailRepositoryModule, DasEntitlementDetailRepositoryImpl dasEntitlementDetailRepositoryImpl) {
        return (DasEntitlementDetailRepository) i.e(dasDetailRepositoryModule.provideDasEntitlementDetailRepository(dasEntitlementDetailRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasEntitlementDetailRepository m17get() {
        return provideDasEntitlementDetailRepository(this.module, (DasEntitlementDetailRepositoryImpl) this.dasEntitlementDetailRepositoryImplProvider.get());
    }
}
