package com.disney.wdpro.ma.das.domain.repositories.facility.di;

import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepository;
import com.disney.wdpro.ma.das.domain.repositories.facility.DasFacilityDetailRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
public final class DasFacilityDetailRepositoryModule_ProvideDasFacilityDetailRepositoryFactory implements e<DasFacilityDetailRepository> {
    private final j<DasFacilityDetailRepositoryImpl> dasFacilityDetailRepositoryImplProvider;
    private final DasFacilityDetailRepositoryModule module;

    private DasFacilityDetailRepositoryModule_ProvideDasFacilityDetailRepositoryFactory(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, j<DasFacilityDetailRepositoryImpl> jVar) {
        this.module = dasFacilityDetailRepositoryModule;
        this.dasFacilityDetailRepositoryImplProvider = jVar;
    }

    public static DasFacilityDetailRepositoryModule_ProvideDasFacilityDetailRepositoryFactory create(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, j<DasFacilityDetailRepositoryImpl> jVar) {
        return new DasFacilityDetailRepositoryModule_ProvideDasFacilityDetailRepositoryFactory(dasFacilityDetailRepositoryModule, jVar);
    }

    public static DasFacilityDetailRepository provideDasFacilityDetailRepository(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, DasFacilityDetailRepositoryImpl dasFacilityDetailRepositoryImpl) {
        return (DasFacilityDetailRepository) i.e(dasFacilityDetailRepositoryModule.provideDasFacilityDetailRepository(dasFacilityDetailRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasFacilityDetailRepository m27get() {
        return provideDasFacilityDetailRepository(this.module, (DasFacilityDetailRepositoryImpl) this.dasFacilityDetailRepositoryImplProvider.get());
    }
}
