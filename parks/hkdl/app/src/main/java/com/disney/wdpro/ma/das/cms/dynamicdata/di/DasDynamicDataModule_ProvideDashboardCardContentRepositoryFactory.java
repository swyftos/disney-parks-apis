package com.disney.wdpro.ma.das.cms.dynamicdata.di;

import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepository;
import com.disney.wdpro.ma.das.cms.dynamicdata.dashboard.DasDashboardCardContentRepositoryImpl;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public final class DasDynamicDataModule_ProvideDashboardCardContentRepositoryFactory implements e<DasDashboardCardContentRepository> {
    private final j<DasDashboardCardContentRepositoryImpl> implProvider;
    private final DasDynamicDataModule module;

    private DasDynamicDataModule_ProvideDashboardCardContentRepositoryFactory(DasDynamicDataModule dasDynamicDataModule, j<DasDashboardCardContentRepositoryImpl> jVar) {
        this.module = dasDynamicDataModule;
        this.implProvider = jVar;
    }

    public static DasDynamicDataModule_ProvideDashboardCardContentRepositoryFactory create(DasDynamicDataModule dasDynamicDataModule, j<DasDashboardCardContentRepositoryImpl> jVar) {
        return new DasDynamicDataModule_ProvideDashboardCardContentRepositoryFactory(dasDynamicDataModule, jVar);
    }

    public static DasDashboardCardContentRepository provideDashboardCardContentRepository(DasDynamicDataModule dasDynamicDataModule, DasDashboardCardContentRepositoryImpl dasDashboardCardContentRepositoryImpl) {
        return (DasDashboardCardContentRepository) i.e(dasDynamicDataModule.provideDashboardCardContentRepository(dasDashboardCardContentRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasDashboardCardContentRepository m25get() {
        return provideDashboardCardContentRepository(this.module, (DasDashboardCardContentRepositoryImpl) this.implProvider.get());
    }
}
