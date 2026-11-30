package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.review_and_confirm.di;

import com.disney.wdpro.ma.support.core.common.MANavigationIconFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsReviewAndConfirmActivityModule_ProvideMANavigationIconFactoryFactory implements e<MANavigationIconFactory> {
    private final OrionFlexModsReviewAndConfirmActivityModule module;

    private OrionFlexModsReviewAndConfirmActivityModule_ProvideMANavigationIconFactoryFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        this.module = orionFlexModsReviewAndConfirmActivityModule;
    }

    public static OrionFlexModsReviewAndConfirmActivityModule_ProvideMANavigationIconFactoryFactory create(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        return new OrionFlexModsReviewAndConfirmActivityModule_ProvideMANavigationIconFactoryFactory(orionFlexModsReviewAndConfirmActivityModule);
    }

    public static MANavigationIconFactory provideMANavigationIconFactory(OrionFlexModsReviewAndConfirmActivityModule orionFlexModsReviewAndConfirmActivityModule) {
        return (MANavigationIconFactory) i.e(orionFlexModsReviewAndConfirmActivityModule.provideMANavigationIconFactory());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MANavigationIconFactory m354get() {
        return provideMANavigationIconFactory(this.module);
    }
}
