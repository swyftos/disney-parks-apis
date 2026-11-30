package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepositoryImpl;

/* JADX INFO: loaded from: classes14.dex */
public final class OrionActivityModule_ProvideMAFacilityRepository$orion_ui_releaseFactory implements jm0.e<MAFacilityRepository> {
    private final OrionActivityModule module;
    private final jm0.j<MAFacilityRepositoryImpl> repoProvider;

    private OrionActivityModule_ProvideMAFacilityRepository$orion_ui_releaseFactory(OrionActivityModule orionActivityModule, jm0.j<MAFacilityRepositoryImpl> jVar) {
        this.module = orionActivityModule;
        this.repoProvider = jVar;
    }

    public static OrionActivityModule_ProvideMAFacilityRepository$orion_ui_releaseFactory create(OrionActivityModule orionActivityModule, jm0.j<MAFacilityRepositoryImpl> jVar) {
        return new OrionActivityModule_ProvideMAFacilityRepository$orion_ui_releaseFactory(orionActivityModule, jVar);
    }

    public static MAFacilityRepository provideMAFacilityRepository$orion_ui_release(OrionActivityModule orionActivityModule, MAFacilityRepositoryImpl mAFacilityRepositoryImpl) {
        return (MAFacilityRepository) jm0.i.e(orionActivityModule.provideMAFacilityRepository$orion_ui_release(mAFacilityRepositoryImpl));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MAFacilityRepository m193get() {
        return provideMAFacilityRepository$orion_ui_release(this.module, (MAFacilityRepositoryImpl) this.repoProvider.get());
    }
}
