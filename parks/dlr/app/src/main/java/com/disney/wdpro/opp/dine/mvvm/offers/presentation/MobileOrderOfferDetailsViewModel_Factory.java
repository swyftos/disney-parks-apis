package com.disney.wdpro.opp.dine.mvvm.offers.presentation;

import com.disney.wdpro.opp.dine.analytics.OfferDetailsScreenAnalyticsManager;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderOfferDetailsViewModel_Factory implements e<MobileOrderOfferDetailsViewModel> {
    private final j<OfferDetailsScreenAnalyticsManager> analyticsManagerProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;

    private MobileOrderOfferDetailsViewModel_Factory(j<OfferDetailsScreenAnalyticsManager> jVar, j<MobileOrderCopyProvider> jVar2) {
        this.analyticsManagerProvider = jVar;
        this.mobileOrderCopyProvider = jVar2;
    }

    public static MobileOrderOfferDetailsViewModel_Factory create(j<OfferDetailsScreenAnalyticsManager> jVar, j<MobileOrderCopyProvider> jVar2) {
        return new MobileOrderOfferDetailsViewModel_Factory(jVar, jVar2);
    }

    public static MobileOrderOfferDetailsViewModel newInstance(OfferDetailsScreenAnalyticsManager offerDetailsScreenAnalyticsManager, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderOfferDetailsViewModel(offerDetailsScreenAnalyticsManager, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderOfferDetailsViewModel m257get() {
        return newInstance((OfferDetailsScreenAnalyticsManager) this.analyticsManagerProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get());
    }
}
