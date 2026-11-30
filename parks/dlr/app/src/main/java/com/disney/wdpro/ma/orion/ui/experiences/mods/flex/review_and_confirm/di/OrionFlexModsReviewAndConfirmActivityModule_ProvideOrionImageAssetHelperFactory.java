package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionDefaultImageAssetHelper;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionImageAssetHelper;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionImageAssetHelperFactory implements e<OrionImageAssetHelper> {
    private final j<OrionDefaultImageAssetHelper> defaultImageAssetHelperProvider;
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionImageAssetHelperFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionDefaultImageAssetHelper> jVar) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
        this.defaultImageAssetHelperProvider = jVar;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionImageAssetHelperFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, j<OrionDefaultImageAssetHelper> jVar) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideOrionImageAssetHelperFactory(orionFlexModsReviewAndConfirmActivityModule, jVar);
    }

    public static OrionImageAssetHelper provideOrionImageAssetHelper(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule, OrionDefaultImageAssetHelper orionDefaultImageAssetHelper) {
        return (OrionImageAssetHelper) i.e(orionFlexModsReviewAndConfirmActivityModule.provideOrionImageAssetHelper(orionDefaultImageAssetHelper));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionImageAssetHelper m358get() {
        return provideOrionImageAssetHelper(this.module, (OrionDefaultImageAssetHelper) this.defaultImageAssetHelperProvider.get());
    }
}
