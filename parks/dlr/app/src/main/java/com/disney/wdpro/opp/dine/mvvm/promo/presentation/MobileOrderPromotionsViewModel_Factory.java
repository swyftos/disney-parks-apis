package com.disney.wdpro.opp.dine.mvvm.promo.presentation;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.MobileOrderPromotionsUseCases;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderPromotionsViewModel_Factory implements e<MobileOrderPromotionsViewModel> {
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderCopyProvider> mobileOrderCopyProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<MobileOrderPromotionsUseCases> useCasesProvider;

    private MobileOrderPromotionsViewModel_Factory(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<OppSession> jVar3, j<MobileOrderPromotionsUseCases> jVar4, j<MobileOrderCopyProvider> jVar5) {
        this.dispatcherProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
        this.oppSessionProvider = jVar3;
        this.useCasesProvider = jVar4;
        this.mobileOrderCopyProvider = jVar5;
    }

    public static MobileOrderPromotionsViewModel_Factory create(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<OppSession> jVar3, j<MobileOrderPromotionsUseCases> jVar4, j<MobileOrderCopyProvider> jVar5) {
        return new MobileOrderPromotionsViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static MobileOrderPromotionsViewModel newInstance(yp.b bVar, OppAnalyticsHelper oppAnalyticsHelper, OppSession oppSession, MobileOrderPromotionsUseCases mobileOrderPromotionsUseCases, MobileOrderCopyProvider mobileOrderCopyProvider) {
        return new MobileOrderPromotionsViewModel(bVar, oppAnalyticsHelper, oppSession, mobileOrderPromotionsUseCases, mobileOrderCopyProvider);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderPromotionsViewModel m292get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppSession) this.oppSessionProvider.get(), (MobileOrderPromotionsUseCases) this.useCasesProvider.get(), (MobileOrderCopyProvider) this.mobileOrderCopyProvider.get());
    }
}
