package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsActivityModule_ProvideOrionImageAssetHelperFactory implements e<OrionImageAssetHelper> {
    private final j<OrionDefaultImageAssetHelper> defaultImageAssetHelperProvider;
    private final OrionFlexModsActivityModule module;

    private OrionFlexModsActivityModule_ProvideOrionImageAssetHelperFactory(OrionFlexModsActivityModule orionFlexModsActivityModule, j<OrionDefaultImageAssetHelper> jVar) {
        this.module = orionFlexModsActivityModule;
        this.defaultImageAssetHelperProvider = jVar;
    }

    public static OrionFlexModsActivityModule_ProvideOrionImageAssetHelperFactory create(OrionFlexModsActivityModule orionFlexModsActivityModule, j<OrionDefaultImageAssetHelper> jVar) {
        return new OrionFlexModsActivityModule_ProvideOrionImageAssetHelperFactory(orionFlexModsActivityModule, jVar);
    }

    public static OrionImageAssetHelper provideOrionImageAssetHelper(OrionFlexModsActivityModule orionFlexModsActivityModule, OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        return (OrionImageAssetHelper) i.e(orionFlexModsActivityModule.provideOrionImageAssetHelper(orionDefaultImageAssetHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionImageAssetHelper m308get() {
        return provideOrionImageAssetHelper(this.module, (OrionDefaultImageAssetHelper) this.defaultImageAssetHelperProvider.get());
    }
}
