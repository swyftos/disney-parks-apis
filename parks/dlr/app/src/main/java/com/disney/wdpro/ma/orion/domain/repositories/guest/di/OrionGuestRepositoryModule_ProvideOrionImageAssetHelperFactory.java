package com.disney.wdpro.ma.orion.domain.repositories.guest.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class OrionGuestRepositoryModule_ProvideOrionImageAssetHelperFactory implements e<OrionImageAssetHelper> {
    private final j<OrionDefaultImageAssetHelper> defaultImageAssetHelperProvider;
    private final OrionGuestRepositoryModule module;

    private OrionGuestRepositoryModule_ProvideOrionImageAssetHelperFactory(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionDefaultImageAssetHelper> jVar) {
        this.module = orionGuestRepositoryModule;
        this.defaultImageAssetHelperProvider = jVar;
    }

    public static OrionGuestRepositoryModule_ProvideOrionImageAssetHelperFactory create(OrionGuestRepositoryModule orionGuestRepositoryModule, j<OrionDefaultImageAssetHelper> jVar) {
        return new OrionGuestRepositoryModule_ProvideOrionImageAssetHelperFactory(orionGuestRepositoryModule, jVar);
    }

    public static OrionImageAssetHelper provideOrionImageAssetHelper(OrionGuestRepositoryModule orionGuestRepositoryModule, OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        return (OrionImageAssetHelper) i.e(orionGuestRepositoryModule.provideOrionImageAssetHelper(orionDefaultImageAssetHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionImageAssetHelper m45get() {
        return provideOrionImageAssetHelper(this.module, (OrionDefaultImageAssetHelper) this.defaultImageAssetHelperProvider.get());
    }
}
