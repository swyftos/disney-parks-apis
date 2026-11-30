package com.disney.wdpro.ma.orion.ui.pam.confirmation;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.domain.repositories.planning.flowtype.PamFlowTypeRepository;
import com.disney.wdpro.ma.orion.ui.legal.v2.navigation.OrionLegalDetailsScreenV2Navigator;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.analytics.OrionPamPaymentConfirmedAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.content.OrionPamPaymentConfirmedScreenContent;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.factory.OrionPamPaymentConfirmedV2ViewTypeFactory;
import com.disney.wdpro.ma.orion.ui.pam.confirmation.navigation.OrionPamPaymentConfirmationNavOutputs;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionPamPaymentConfirmedViewModel_Factory implements tk0.e<OrionPamPaymentConfirmedViewModel> {
    private final j<OrionPamPaymentConfirmedAnalyticsHelper> analyticsHelperProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> cmsDynamicDataProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionLegalDetailsScreenV2Navigator> legalNavigatorProvider;
    private final j<OrionPamPaymentConfirmationNavOutputs> navOutputsProvider;
    private final j<PamFlowTypeRepository> pamFlowTypeRepositoryProvider;
    private final j<MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent>> screenContentRepositoryProvider;
    private final j<OrionPamPaymentConfirmedV2ViewTypeFactory> viewItemsFactoryProvider;

    private OrionPamPaymentConfirmedViewModel_Factory(j<MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent>> jVar, j<OrionPamPaymentConfirmedV2ViewTypeFactory> jVar2, j<OrionLegalDetailsScreenV2Navigator> jVar3, j<OrionPamPaymentConfirmationNavOutputs> jVar4, j<o> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6, j<OrionPamPaymentConfirmedAnalyticsHelper> jVar7, j<PamFlowTypeRepository> jVar8) {
        this.screenContentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.legalNavigatorProvider = jVar3;
        this.navOutputsProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.cmsDynamicDataProvider = jVar6;
        this.analyticsHelperProvider = jVar7;
        this.pamFlowTypeRepositoryProvider = jVar8;
    }

    public static OrionPamPaymentConfirmedViewModel_Factory create(j<MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent>> jVar, j<OrionPamPaymentConfirmedV2ViewTypeFactory> jVar2, j<OrionLegalDetailsScreenV2Navigator> jVar3, j<OrionPamPaymentConfirmationNavOutputs> jVar4, j<o> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6, j<OrionPamPaymentConfirmedAnalyticsHelper> jVar7, j<PamFlowTypeRepository> jVar8) {
        return new OrionPamPaymentConfirmedViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static OrionPamPaymentConfirmedViewModel newInstance(MAScreenContentSuspendRepository<OrionPamPaymentConfirmedScreenContent> mAScreenContentSuspendRepository, OrionPamPaymentConfirmedV2ViewTypeFactory orionPamPaymentConfirmedV2ViewTypeFactory, OrionLegalDetailsScreenV2Navigator orionLegalDetailsScreenV2Navigator, OrionPamPaymentConfirmationNavOutputs orionPamPaymentConfirmationNavOutputs, o oVar, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData, OrionPamPaymentConfirmedAnalyticsHelper orionPamPaymentConfirmedAnalyticsHelper, PamFlowTypeRepository pamFlowTypeRepository) {
        return new OrionPamPaymentConfirmedViewModel(mAScreenContentSuspendRepository, orionPamPaymentConfirmedV2ViewTypeFactory, orionLegalDetailsScreenV2Navigator, orionPamPaymentConfirmationNavOutputs, oVar, magicAccessDynamicData, orionPamPaymentConfirmedAnalyticsHelper, pamFlowTypeRepository);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionPamPaymentConfirmedViewModel m527get() {
        return newInstance((MAScreenContentSuspendRepository) this.screenContentRepositoryProvider.get(), (OrionPamPaymentConfirmedV2ViewTypeFactory) this.viewItemsFactoryProvider.get(), (OrionLegalDetailsScreenV2Navigator) this.legalNavigatorProvider.get(), (OrionPamPaymentConfirmationNavOutputs) this.navOutputsProvider.get(), (o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.cmsDynamicDataProvider.get(), (OrionPamPaymentConfirmedAnalyticsHelper) this.analyticsHelperProvider.get(), (PamFlowTypeRepository) this.pamFlowTypeRepositoryProvider.get());
    }
}
