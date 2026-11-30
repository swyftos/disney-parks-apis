package com.disney.wdpro.ma.orion.ui.pam_party_model;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_show_party_modal.PamPurchasedPartyModalScreenContent;
import com.disney.wdpro.ma.orion.ui.pam_party_model.navigation.PamPurchasedPartyModelScreenNavigator;
import com.disney.wdpro.ma.orion.ui.pam_party_model.view_factory.PamPurchasedPartyModalViewItemsFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class PamPurchasedPartyModalViewModel_Factory implements e<PamPurchasedPartyModalViewModel> {
    private final j<MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MAParkAppConfiguration> maParkAppConfigurationProvider;
    private final j<MagicAccessDynamicData<OrionCMSDocument>> orionCmsDynamicDataProvider;
    private final j<PamPurchasedPartyModelScreenNavigator> pamPurchasedPartyModelScreenNavigatorProvider;
    private final j<PamPurchasedPartyModalViewItemsFactory> viewItemsFactoryProvider;

    private PamPurchasedPartyModalViewModel_Factory(j<MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent>> jVar, j<PamPurchasedPartyModalViewItemsFactory> jVar2, j<PamPurchasedPartyModelScreenNavigator> jVar3, j<o> jVar4, j<MAParkAppConfiguration> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6) {
        this.contentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.pamPurchasedPartyModelScreenNavigatorProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.maParkAppConfigurationProvider = jVar5;
        this.orionCmsDynamicDataProvider = jVar6;
    }

    public static PamPurchasedPartyModalViewModel_Factory create(j<MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent>> jVar, j<PamPurchasedPartyModalViewItemsFactory> jVar2, j<PamPurchasedPartyModelScreenNavigator> jVar3, j<o> jVar4, j<MAParkAppConfiguration> jVar5, j<MagicAccessDynamicData<OrionCMSDocument>> jVar6) {
        return new PamPurchasedPartyModalViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static PamPurchasedPartyModalViewModel newInstance(MAScreenContentSuspendRepository<PamPurchasedPartyModalScreenContent> mAScreenContentSuspendRepository, PamPurchasedPartyModalViewItemsFactory pamPurchasedPartyModalViewItemsFactory, PamPurchasedPartyModelScreenNavigator pamPurchasedPartyModelScreenNavigator, o oVar, MAParkAppConfiguration mAParkAppConfiguration, MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        return new PamPurchasedPartyModalViewModel(mAScreenContentSuspendRepository, pamPurchasedPartyModalViewItemsFactory, pamPurchasedPartyModelScreenNavigator, oVar, mAParkAppConfiguration, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public PamPurchasedPartyModalViewModel m581get() {
        return newInstance((MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (PamPurchasedPartyModalViewItemsFactory) this.viewItemsFactoryProvider.get(), (PamPurchasedPartyModelScreenNavigator) this.pamPurchasedPartyModelScreenNavigatorProvider.get(), (o) this.crashHelperProvider.get(), (MAParkAppConfiguration) this.maParkAppConfigurationProvider.get(), (MagicAccessDynamicData) this.orionCmsDynamicDataProvider.get());
    }
}
