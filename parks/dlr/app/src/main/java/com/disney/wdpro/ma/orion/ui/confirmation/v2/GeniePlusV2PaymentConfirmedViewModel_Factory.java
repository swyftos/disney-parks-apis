package com.disney.wdpro.ma.orion.ui.confirmation.v2;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2.OrionPaymentOrderConfirmedV2ScreenContent;
import com.disney.wdpro.ma.orion.ui.confirmation.navigation.OrionPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.analytics.GenieOrionV2PaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.confirmation.v2.factory.OrionPaymentConfirmedV2ViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class GeniePlusV2PaymentConfirmedViewModel_Factory implements tk0.e<GeniePlusV2PaymentConfirmedViewModel> {
    private final j<GenieOrionV2PaymentConfirmedAnalyticsHelper> analyticsHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionLegalDetailsScreenV2Navigator> legalNavigatorProvider;
    private final j<OrionPaymentConfirmationNavOutputs> navOutputsProvider;
    private final j<MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent>> screenContentRepositoryProvider;
    private final j<x> timeProvider;
    private final j<OrionPaymentConfirmedV2ViewTypeFactory> viewItemsFactoryProvider;

    private GeniePlusV2PaymentConfirmedViewModel_Factory(j<MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent>> jVar, j<OrionPaymentConfirmedV2ViewTypeFactory> jVar2, j<OrionLegalDetailsScreenV2Navigator> jVar3, j<OrionPaymentConfirmationNavOutputs> jVar4, j<o> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6, j<GenieOrionV2PaymentConfirmedAnalyticsHelper> jVar7, j<x> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.legalNavigatorProvider = jVar3;
        this.navOutputsProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.cmsDynamicDataProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.timeProvider = jVar8;
    }

    public static GeniePlusV2PaymentConfirmedViewModel_Factory create(j<MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent>> jVar, j<OrionPaymentConfirmedV2ViewTypeFactory> jVar2, j<OrionLegalDetailsScreenV2Navigator> jVar3, j<OrionPaymentConfirmationNavOutputs> jVar4, j<o> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6, j<GenieOrionV2PaymentConfirmedAnalyticsHelper> jVar7, j<x> jVar8) {
        return new GeniePlusV2PaymentConfirmedViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static GeniePlusV2PaymentConfirmedViewModel newInstance(MAScreenContentSuspendRepository<OrionPaymentOrderConfirmedV2ScreenContent> mAScreenContentSuspendRepository, OrionPaymentConfirmedV2ViewTypeFactory orionPaymentConfirmedV2ViewTypeFactory, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, OrionPaymentConfirmationNavOutputs orionPaymentConfirmationNavOutputs, o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, GenieOrionV2PaymentConfirmedAnalyticsHelper genieOrionV2PaymentConfirmedAnalyticsHelper, x xVar) {
        return new GeniePlusV2PaymentConfirmedViewModel(mAScreenContentSuspendRepository, orionPaymentConfirmedV2ViewTypeFactory, orionLegalDetailsScreenV2Navigator, orionPaymentConfirmationNavOutputs, oVar, magicAccessDynamicData, genieOrionV2PaymentConfirmedAnalyticsHelper, xVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GeniePlusV2PaymentConfirmedViewModel m89get() {
        return newInstance((MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (OrionPaymentConfirmedV2ViewTypeFactory) this.viewItemsFactoryProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalNavigatorProvider.get(), (OrionPaymentConfirmationNavOutputs) this.navOutputsProvider.get(), (o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get(), (GenieOrionV2PaymentConfirmedAnalyticsHelper) this.analyticsHelperProvider.get(), (x) this.timeProvider.get());
    }
}
