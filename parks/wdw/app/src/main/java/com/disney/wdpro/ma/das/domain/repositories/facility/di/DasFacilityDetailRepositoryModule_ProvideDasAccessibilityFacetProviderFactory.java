package com.disney.wdpro.ma.das.domain.repositories.facility.di;

import com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider;
import com.disney.wdpro.ma.das.domain.repositories.facility.DefaultDasAccessibilityFacetProvider;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes5.dex */
public final class DasFacilityDetailRepositoryModule_ProvideDasAccessibilityFacetProviderFactory implements e<DasAccessibilityFacetProvider> {
    private final j<DefaultDasAccessibilityFacetProvider> defaultDasAccessibilityFacetProvider;
    private final DasFacilityDetailRepositoryModule module;

    private DasFacilityDetailRepositoryModule_ProvideDasAccessibilityFacetProviderFactory(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, j<DefaultDasAccessibilityFacetProvider> jVar) {
        this.module = dasFacilityDetailRepositoryModule;
        this.defaultDasAccessibilityFacetProvider = jVar;
    }

    public static DasFacilityDetailRepositoryModule_ProvideDasAccessibilityFacetProviderFactory create(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, j<DefaultDasAccessibilityFacetProvider> jVar) {
        return new DasFacilityDetailRepositoryModule_ProvideDasAccessibilityFacetProviderFactory(dasFacilityDetailRepositoryModule, jVar);
    }

    public static DasAccessibilityFacetProvider provideDasAccessibilityFacetProvider(DasFacilityDetailRepositoryModule dasFacilityDetailRepositoryModule, DefaultDasAccessibilityFacetProvider defaultDasAccessibilityFacetProvider) {
        return (DasAccessibilityFacetProvider) i.e(dasFacilityDetailRepositoryModule.provideDasAccessibilityFacetProvider(defaultDasAccessibilityFacetProvider));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasAccessibilityFacetProvider m272get() {
        return provideDasAccessibilityFacetProvider(this.module, (DefaultDasAccessibilityFacetProvider) this.defaultDasAccessibilityFacetProvider.get());
    }
}
