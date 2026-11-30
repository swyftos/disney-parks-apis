package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.presentation;

import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.monitoring.order_detail.MobileOrderOrderDetailEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.MobileOrderChangeArrivalWindowsUseCases;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderChangeArrivalWindowViewModel_Factory implements tk0.e<MobileOrderChangeArrivalWindowViewModel> {
    private final j<MobileOrderCopyProvider> copyProvider;
    private final j<yp.b> dispatcherProvider;
    private final j<MobileOrderOrderDetailEventRecorder> eventRecorderProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppCrashHelper> oppCrashHelperProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;
    private final j<MobileOrderChangeArrivalWindowsUseCases> useCasesProvider;

    private MobileOrderChangeArrivalWindowViewModel_Factory(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<OppTimeFormatter> jVar3, j<MobileOrderCopyProvider> jVar4, j<OppCrashHelper> jVar5, j<MobileOrderOrderDetailEventRecorder> jVar6, j<MobileOrderChangeArrivalWindowsUseCases> jVar7) {
        this.dispatcherProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
        this.oppTimeFormatterProvider = jVar3;
        this.copyProvider = jVar4;
        this.oppCrashHelperProvider = jVar5;
        this.eventRecorderProvider = jVar6;
        this.useCasesProvider = jVar7;
    }

    public static MobileOrderChangeArrivalWindowViewModel_Factory create(j<yp.b> jVar, j<OppAnalyticsHelper> jVar2, j<OppTimeFormatter> jVar3, j<MobileOrderCopyProvider> jVar4, j<OppCrashHelper> jVar5, j<MobileOrderOrderDetailEventRecorder> jVar6, j<MobileOrderChangeArrivalWindowsUseCases> jVar7) {
        return new MobileOrderChangeArrivalWindowViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static MobileOrderChangeArrivalWindowViewModel newInstance(yp.b bVar, OppAnalyticsHelper oppAnalyticsHelper, OppTimeFormatter oppTimeFormatter, MobileOrderCopyProvider mobileOrderCopyProvider, OppCrashHelper oppCrashHelper, MobileOrderOrderDetailEventRecorder mobileOrderOrderDetailEventRecorder, MobileOrderChangeArrivalWindowsUseCases mobileOrderChangeArrivalWindowsUseCases) {
        return new MobileOrderChangeArrivalWindowViewModel(bVar, oppAnalyticsHelper, oppTimeFormatter, mobileOrderCopyProvider, oppCrashHelper, mobileOrderOrderDetailEventRecorder, mobileOrderChangeArrivalWindowsUseCases);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderChangeArrivalWindowViewModel m86get() {
        return newInstance((yp.b) this.dispatcherProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (MobileOrderCopyProvider) this.copyProvider.get(), (OppCrashHelper) this.oppCrashHelperProvider.get(), (MobileOrderOrderDetailEventRecorder) this.eventRecorderProvider.get(), (MobileOrderChangeArrivalWindowsUseCases) this.useCasesProvider.get());
    }
}
