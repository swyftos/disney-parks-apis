package com.disney.wdpro.opp.dine.mvvm.menu.presentation;

import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.menu.MobileOrderMenuEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.MobileOrderMenuUseCases;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderMenuViewModel_Factory implements tk0.e<MobileOrderMenuViewModel> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderMenuEventRecorder> eventRecorderProvider;
    private final j<MobileOrderMenuUseCases> menuUseCasesProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppConfiguration> oppConfigurationProvider;
    private final j<OppSession> oppSessionProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private MobileOrderMenuViewModel_Factory(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<OppTimeFormatter> jVar3, j<OppConfiguration> jVar4, j<MobileOrderMenuEventRecorder> jVar5, j<MobileOrderCopyProvider> jVar6, j<MobileOrderMenuUseCases> jVar7, j<yp.b> jVar8) {
        this.oppSessionProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
        this.oppConfigurationProvider = jVar4;
        this.eventRecorderProvider = jVar5;
        this.copyProvider = jVar6;
        this.menuUseCasesProvider = jVar7;
        this.dispatcherProvider = jVar8;
    }

    public static MobileOrderMenuViewModel_Factory create(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2, j<OppTimeFormatter> jVar3, j<OppConfiguration> jVar4, j<MobileOrderMenuEventRecorder> jVar5, j<MobileOrderCopyProvider> jVar6, j<MobileOrderMenuUseCases> jVar7, j<yp.b> jVar8) {
        return new MobileOrderMenuViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static MobileOrderMenuViewModel newInstance(OppSession oppSession, OppAnalyticsHelper oppAnalyticsHelper, OppTimeFormatter oppTimeFormatter, OppConfiguration oppConfiguration, MobileOrderMenuEventRecorder mobileOrderMenuEventRecorder, MobileOrderCopyProvider mobileOrderCopyProvider, MobileOrderMenuUseCases mobileOrderMenuUseCases, yp.b bVar) {
        return new MobileOrderMenuViewModel(oppSession, oppAnalyticsHelper, oppTimeFormatter, oppConfiguration, mobileOrderMenuEventRecorder, mobileOrderCopyProvider, mobileOrderMenuUseCases, bVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderMenuViewModel m230get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (OppConfiguration) this.oppConfigurationProvider.get(), (MobileOrderMenuEventRecorder) this.eventRecorderProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (MobileOrderMenuUseCases) this.menuUseCasesProvider.get(), (yp.b) this.dispatcherProvider.get());
    }
}
