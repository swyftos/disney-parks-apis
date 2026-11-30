package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal.PamPurchasedEntitlementModalScreenContent;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionInternalDeepLinks;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionPamDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.PamPurchasedEntitlementAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.mapper.PamPurchasedEntitlementHalfStackCtaContentModelMapper;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.navigation.PamPurchasedEntitlementModelScreenNavigator;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.view_factory.PamPurchasedEntitlementModalViewItemsFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedEntitlementModalViewModel_Factory implements tk0.e<PamPurchasedEntitlementModalViewModel> {
    private final j<PamPurchasedEntitlementAnalyticsHelper> analyticsHelperProvider;
    private final j<MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<PamPurchasedEntitlementHalfStackCtaContentModelMapper> halfStackCtaContentModelMapperProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> orionCmsDynamicDataProvider;
    private final j<OrionInternalDeepLinks> orionInternalDeepLinksProvider;
    private final j<OrionPamDeepLinkFactory> orionPamDeepLinkFactoryProvider;
    private final j<PamPurchasedEntitlementModelScreenNavigator> pamPurchasedEntitlementModelScreenNavigatorProvider;
    private final j<x> timeProvider;
    private final j<PamPurchasedEntitlementModalViewItemsFactory> viewItemsFactoryProvider;

    private PamPurchasedEntitlementModalViewModel_Factory(j<MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent>> jVar, j<PamPurchasedEntitlementModalViewItemsFactory> jVar2, j<PamPurchasedEntitlementModelScreenNavigator> jVar3, j<OrionInternalDeepLinks> jVar4, j<o> jVar5, j<PamPurchasedEntitlementAnalyticsHelper> jVar6, j<PamPurchasedEntitlementHalfStackCtaContentModelMapper> jVar7, j<MAParkAppConfiguration> jVar8, j<OrionPamDeepLinkFactory> jVar9, j<x> jVar10, j<MagicAccessDynamicData<OrionCMSDocument>> jVar11) {
        this.contentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.pamPurchasedEntitlementModelScreenNavigatorProvider = jVar3;
        this.orionInternalDeepLinksProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
        this.halfStackCtaContentModelMapperProvider = jVar7;
        this.maParkAppConfigurationProvider = jVar8;
        this.orionPamDeepLinkFactoryProvider = jVar9;
        this.timeProvider = jVar10;
        this.orionCmsDynamicDataProvider = jVar11;
    }

    public static PamPurchasedEntitlementModalViewModel_Factory create(j<MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent>> jVar, j<PamPurchasedEntitlementModalViewItemsFactory> jVar2, j<PamPurchasedEntitlementModelScreenNavigator> jVar3, j<OrionInternalDeepLinks> jVar4, j<o> jVar5, j<PamPurchasedEntitlementAnalyticsHelper> jVar6, j<PamPurchasedEntitlementHalfStackCtaContentModelMapper> jVar7, j<MAParkAppConfiguration> jVar8, j<OrionPamDeepLinkFactory> jVar9, j<x> jVar10, j<MagicAccessDynamicData<OrionCMSDocument>> jVar11) {
        return new PamPurchasedEntitlementModalViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static PamPurchasedEntitlementModalViewModel newInstance(MAScreenContentSuspendRepository<PamPurchasedEntitlementModalScreenContent> mAScreenContentSuspendRepository, PamPurchasedEntitlementModalViewItemsFactory pamPurchasedEntitlementModalViewItemsFactory, PamPurchasedEntitlementModelScreenNavigator pamPurchasedEntitlementModelScreenNavigator, OrionInternalDeepLinks orionInternalDeepLinks, o oVar, PamPurchasedEntitlementAnalyticsHelper pamPurchasedEntitlementAnalyticsHelper, PamPurchasedEntitlementHalfStackCtaContentModelMapper pamPurchasedEntitlementHalfStackCtaContentModelMapper, MAParkAppConfiguration mAParkAppConfiguration, OrionPamDeepLinkFactory orionPamDeepLinkFactory, x xVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new PamPurchasedEntitlementModalViewModel(mAScreenContentSuspendRepository, pamPurchasedEntitlementModalViewItemsFactory, pamPurchasedEntitlementModelScreenNavigator, orionInternalDeepLinks, oVar, pamPurchasedEntitlementAnalyticsHelper, pamPurchasedEntitlementHalfStackCtaContentModelMapper, mAParkAppConfiguration, orionPamDeepLinkFactory, xVar, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedEntitlementModalViewModel m788get() {
        return newInstance((MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (PamPurchasedEntitlementModalViewItemsFactory) this.viewItemsFactoryProvider.get(), (PamPurchasedEntitlementModelScreenNavigator) this.pamPurchasedEntitlementModelScreenNavigatorProvider.get(), (OrionInternalDeepLinks) this.orionInternalDeepLinksProvider.get(), (o) this.crashHelperProvider.get(), (PamPurchasedEntitlementAnalyticsHelper) this.analyticsHelperProvider.get(), (PamPurchasedEntitlementHalfStackCtaContentModelMapper) this.halfStackCtaContentModelMapperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get(), (OrionPamDeepLinkFactory) this.orionPamDeepLinkFactoryProvider.get(), (x) this.timeProvider.get(), (MagicAccessDynamicData) this.orionCmsDynamicDataProvider.get());
    }
}
