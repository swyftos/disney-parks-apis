package com.disney.wdpro.ma.orion.ui.confirmation;

import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionScreenContentRepository;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.OrionPaymentOrderConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.confirmation.analytics.OrionPaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPaymentConfirmedViewModel_Factory implements e<OrionPaymentConfirmedViewModel> {
    private final j<OrionPaymentConfirmedAnalyticsHelper> analyticsHelperProvider;
    private final j<OrionPaymentConfirmationNavOutputs> navOutputsProvider;
    private final j<OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent>> screenContentRepositoryProvider;
    private final j<OrionPaymentConfirmedViewTypeFactory> viewTypeFactoryProvider;

    private OrionPaymentConfirmedViewModel_Factory(j<OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent>> jVar, j<OrionPaymentConfirmedViewTypeFactory> jVar2, j<OrionPaymentConfirmedAnalyticsHelper> jVar3, j<OrionPaymentConfirmationNavOutputs> jVar4) {
        this.screenContentRepositoryProvider = jVar;
        this.viewTypeFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.navOutputsProvider = jVar4;
    }

    public static OrionPaymentConfirmedViewModel_Factory create(j<OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent>> jVar, j<OrionPaymentConfirmedViewTypeFactory> jVar2, j<OrionPaymentConfirmedAnalyticsHelper> jVar3, j<OrionPaymentConfirmationNavOutputs> jVar4) {
        return new OrionPaymentConfirmedViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionPaymentConfirmedViewModel newInstance(OrionScreenContentRepository<OrionPaymentOrderConfirmedScreenContent> orionScreenContentRepository, OrionPaymentConfirmedViewTypeFactory orionPaymentConfirmedViewTypeFactory, OrionPaymentConfirmedAnalyticsHelper orionPaymentConfirmedAnalyticsHelper, OrionPaymentConfirmationNavOutputs orionPaymentConfirmationNavOutputs) {
        return new OrionPaymentConfirmedViewModel(orionScreenContentRepository, orionPaymentConfirmedViewTypeFactory, orionPaymentConfirmedAnalyticsHelper, orionPaymentConfirmationNavOutputs);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPaymentConfirmedViewModel m67get() {
        return newInstance((OrionScreenContentRepository) this.screenContentRepositoryProvider.get(), (OrionPaymentConfirmedViewTypeFactory) this.viewTypeFactoryProvider.get(), (OrionPaymentConfirmedAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionPaymentConfirmationNavOutputs) this.navOutputsProvider.get());
    }
}
