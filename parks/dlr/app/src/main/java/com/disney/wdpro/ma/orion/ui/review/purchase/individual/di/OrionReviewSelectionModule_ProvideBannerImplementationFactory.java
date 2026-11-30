package com.disney.wdpro.ma.orion.ui.review.purchase.individual.di;

import com.disney.wdpro.ma.support.banner.MABannerFactory;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionReviewSelectionModule_ProvideBannerImplementationFactory implements e<MABannerFactory> {
    private final OrionReviewSelectionModule module;

    private OrionReviewSelectionModule_ProvideBannerImplementationFactory(OrionReviewSelectionModule orionReviewSelectionModule) {
        this.module = orionReviewSelectionModule;
    }

    public static OrionReviewSelectionModule_ProvideBannerImplementationFactory create(OrionReviewSelectionModule orionReviewSelectionModule) {
        return new OrionReviewSelectionModule_ProvideBannerImplementationFactory(orionReviewSelectionModule);
    }

    public static MABannerFactory provideBannerImplementation(OrionReviewSelectionModule orionReviewSelectionModule) {
        return (MABannerFactory) i.e(orionReviewSelectionModule.provideBannerImplementation());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MABannerFactory m900get() {
        return provideBannerImplementation(this.module);
    }
}
