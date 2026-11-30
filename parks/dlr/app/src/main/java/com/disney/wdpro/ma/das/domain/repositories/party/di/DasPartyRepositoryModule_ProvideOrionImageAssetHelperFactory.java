package com.disney.wdpro.ma.das.domain.repositories.party.di;

import com.disney.wdpro.ma.das.domain.repositories.party.DasDefaultGuestImageAssetHelper;
import com.disney.wdpro.ma.das.domain.repositories.party.DasGuestImageAssetHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public final class DasPartyRepositoryModule_ProvideOrionImageAssetHelperFactory implements e<DasGuestImageAssetHelper> {
    private final j<DasDefaultGuestImageAssetHelper> defaultImageAssetHelperProvider;
    private final DasPartyRepositoryModule module;

    private DasPartyRepositoryModule_ProvideOrionImageAssetHelperFactory(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasDefaultGuestImageAssetHelper> jVar) {
        this.module = dasPartyRepositoryModule;
        this.defaultImageAssetHelperProvider = jVar;
    }

    public static DasPartyRepositoryModule_ProvideOrionImageAssetHelperFactory create(DasPartyRepositoryModule dasPartyRepositoryModule, j<DasDefaultGuestImageAssetHelper> jVar) {
        return new DasPartyRepositoryModule_ProvideOrionImageAssetHelperFactory(dasPartyRepositoryModule, jVar);
    }

    public static DasGuestImageAssetHelper provideOrionImageAssetHelper(DasPartyRepositoryModule dasPartyRepositoryModule, DasDefaultGuestImageAssetHelper dasDefaultGuestImageAssetHelper) {
        return (DasGuestImageAssetHelper) i.e(dasPartyRepositoryModule.provideOrionImageAssetHelper(dasDefaultGuestImageAssetHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public DasGuestImageAssetHelper m276get() {
        return provideOrionImageAssetHelper(this.module, (DasDefaultGuestImageAssetHelper) this.defaultImageAssetHelperProvider.get());
    }
}
