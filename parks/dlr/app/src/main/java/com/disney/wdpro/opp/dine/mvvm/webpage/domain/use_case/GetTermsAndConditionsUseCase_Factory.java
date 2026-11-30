package com.disney.wdpro.opp.dine.mvvm.webpage.domain.use_case;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.util.OppDineAssetManager;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class GetTermsAndConditionsUseCase_Factory implements e<GetTermsAndConditionsUseCase> {
    private final j<OppDineAssetManager> assetManagerProvider;
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppSession> oppSessionProvider;

    private GetTermsAndConditionsUseCase_Factory(j<OppDineAssetManager> jVar, j<OppSession> jVar2, j<OppConfiguration> jVar3, j<MobileOrderCopyProvider> jVar4) {
        this.assetManagerProvider = jVar;
        this.oppSessionProvider = jVar2;
        this.oppConfigurationProvider = jVar3;
        this.copyProvider = jVar4;
    }

    public static GetTermsAndConditionsUseCase_Factory create(j<OppDineAssetManager> jVar, j<OppSession> jVar2, j<OppConfiguration> jVar3, j<MobileOrderCopyProvider> jVar4) {
        return new GetTermsAndConditionsUseCase_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static GetTermsAndConditionsUseCase newInstance(OppDineAssetManager oppDineAssetManager, OppSession oppSession, OppConfiguration oppConfiguration, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new GetTermsAndConditionsUseCase(oppDineAssetManager, oppSession, oppConfiguration, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public GetTermsAndConditionsUseCase m358get() {
        return newInstance((OppDineAssetManager) this.assetManagerProvider.get(), (OppSession) this.oppSessionProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get());
    }
}
