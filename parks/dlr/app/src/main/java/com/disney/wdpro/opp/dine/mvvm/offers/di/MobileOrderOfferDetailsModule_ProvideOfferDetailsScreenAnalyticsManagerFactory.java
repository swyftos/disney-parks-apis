package com.disney.wdpro.opp.dine.mvvm.offers.di;

import com.disney.wdpro.opp.dine.analytics.OfferDetailsScreenAnalyticsManager;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderOfferDetailsModule_ProvideOfferDetailsScreenAnalyticsManagerFactory implements e<OfferDetailsScreenAnalyticsManager> {
    private final j<OfferDetailsScreenAnalyticsManager> implProvider;
    private final MobileOrderOfferDetailsModule module;

    private MobileOrderOfferDetailsModule_ProvideOfferDetailsScreenAnalyticsManagerFactory(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, j<OfferDetailsScreenAnalyticsManager> jVar) {
        this.module = mobileOrderOfferDetailsModule;
        this.implProvider = jVar;
    }

    public static MobileOrderOfferDetailsModule_ProvideOfferDetailsScreenAnalyticsManagerFactory create(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, j<OfferDetailsScreenAnalyticsManager> jVar) {
        return new MobileOrderOfferDetailsModule_ProvideOfferDetailsScreenAnalyticsManagerFactory(mobileOrderOfferDetailsModule, jVar);
    }

    public static OfferDetailsScreenAnalyticsManager provideOfferDetailsScreenAnalyticsManager(MobileOrderOfferDetailsModule mobileOrderOfferDetailsModule, OfferDetailsScreenAnalyticsManager offerDetailsScreenAnalyticsManager) {
        return (OfferDetailsScreenAnalyticsManager) i.e(mobileOrderOfferDetailsModule.provideOfferDetailsScreenAnalyticsManager(offerDetailsScreenAnalyticsManager));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OfferDetailsScreenAnalyticsManager m254get() {
        return provideOfferDetailsScreenAnalyticsManager(this.module, (OfferDetailsScreenAnalyticsManager) this.implProvider.get());
    }
}
