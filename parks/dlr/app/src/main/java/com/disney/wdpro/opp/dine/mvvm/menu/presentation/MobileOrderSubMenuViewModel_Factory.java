package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderSubMenuUseCases;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderSubMenuViewModel_Factory implements tk0.e<MobileOrderSubMenuViewModel> {
    private final j<MobileOrderMenuEventRecorder> eventRecorderProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<MobileOrderSubMenuUseCases> subMenuUseCasesProvider;

    private MobileOrderSubMenuViewModel_Factory(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<MobileOrderMenuEventRecorder> jVar3, j<MobileOrderSubMenuUseCases> jVar4) {
        this.oppSessionProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
        this.eventRecorderProvider = jVar3;
        this.subMenuUseCasesProvider = jVar4;
    }

    public static MobileOrderSubMenuViewModel_Factory create(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<MobileOrderMenuEventRecorder> jVar3, j<MobileOrderSubMenuUseCases> jVar4) {
        return new MobileOrderSubMenuViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static MobileOrderSubMenuViewModel newInstance(OppSession oppSession, OppAnalyticsHelper oppAnalyticsHelper, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderSubMenuUseCases mobileOrderSubMenuUseCases) {
        return new MobileOrderSubMenuViewModel(oppSession, oppAnalyticsHelper, mobileOrderMenuEventRecorder, mobileOrderSubMenuUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderSubMenuViewModel m232get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (MobileOrderMenuEventRecorder) this.eventRecorderProvider.get(), (MobileOrderSubMenuUseCases) this.subMenuUseCasesProvider.get());
    }
}
