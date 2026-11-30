package com.disney.wdpro.ma.detail.ui.cancel;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSDocument;
import com.disney.wdpro.ma.detail.domain.repositories.cancel.CancelEntitlementsRepository;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.factory.MAChoosePartyScreenFactory;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.manager.MACancelPartyManager;
import com.disney.wdpro.ma.detail.ui.cancel.choose_party.model.MAEntitlementPartyGuestUiModel;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class MACancelPartyViewModel_Factory implements tk0.e<MACancelPartyViewModel> {
    private final j<CancelEntitlementsRepository> cancelEntitlementsRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<MagicAccessDynamicData<MADetailCMSDocument>> dynamicDataProvider;
    private final j<MACancelPartyManager> partyManagerProvider;
    private final j<MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel>> screenFactoryProvider;

    private MACancelPartyViewModel_Factory(j<MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel>> jVar, j<MACancelPartyManager> jVar2, j<CancelEntitlementsRepository> jVar3, j<o> jVar4, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar5) {
        this.screenFactoryProvider = jVar;
        this.partyManagerProvider = jVar2;
        this.cancelEntitlementsRepositoryProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.dynamicDataProvider = jVar5;
    }

    public static MACancelPartyViewModel_Factory create(j<MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel>> jVar, j<MACancelPartyManager> jVar2, j<CancelEntitlementsRepository> jVar3, j<o> jVar4, j<MagicAccessDynamicData<MADetailCMSDocument>> jVar5) {
        return new MACancelPartyViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MACancelPartyViewModel newInstance(MAChoosePartyScreenFactory<MAEntitlementPartyGuestUiModel> mAChoosePartyScreenFactory, MACancelPartyManager mACancelPartyManager, CancelEntitlementsRepository cancelEntitlementsRepository, o oVar, MagicAccessDynamicData<MADetailCMSDocument> magicAccessDynamicData) {
        return new MACancelPartyViewModel(mAChoosePartyScreenFactory, mACancelPartyManager, cancelEntitlementsRepository, oVar, magicAccessDynamicData);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MACancelPartyViewModel m36get() {
        return newInstance((MAChoosePartyScreenFactory) this.screenFactoryProvider.get(), (MACancelPartyManager) this.partyManagerProvider.get(), (CancelEntitlementsRepository) this.cancelEntitlementsRepositoryProvider.get(), (o) this.crashHelperProvider.get(), (MagicAccessDynamicData) this.dynamicDataProvider.get());
    }
}
