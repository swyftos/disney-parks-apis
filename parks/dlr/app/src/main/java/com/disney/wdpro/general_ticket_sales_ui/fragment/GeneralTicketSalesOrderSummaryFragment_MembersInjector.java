package com.disney.wdpro.general_ticket_sales_ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment_MembersInjector;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.monitor.l;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeneralTicketSalesOrderSummaryFragment_MembersInjector implements sk0.b<GeneralTicketSalesOrderSummaryFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<l> locationMonitorProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider2;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private GeneralTicketSalesOrderSummaryFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<ResidentOfferManager> jVar12, j<l> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.residentOfferManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
        this.residentOfferManagerProvider2 = jVar12;
        this.locationMonitorProvider = jVar13;
    }

    public static sk0.b<GeneralTicketSalesOrderSummaryFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<RemoteConfiguration> jVar10, j<com.disney.wdpro.commons.utils.a> jVar11, j<ResidentOfferManager> jVar12, j<l> jVar13) {
        return new GeneralTicketSalesOrderSummaryFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectLocationMonitor(GeneralTicketSalesOrderSummaryFragment generalTicketSalesOrderSummaryFragment, l lVar) {
        generalTicketSalesOrderSummaryFragment.locationMonitor = lVar;
    }

    public static void injectResidentOfferManager(GeneralTicketSalesOrderSummaryFragment generalTicketSalesOrderSummaryFragment, ResidentOfferManager residentOfferManager) {
        generalTicketSalesOrderSummaryFragment.residentOfferManager = residentOfferManager;
    }

    public void injectMembers(GeneralTicketSalesOrderSummaryFragment generalTicketSalesOrderSummaryFragment) {
        com.disney.wdpro.commons.g.d(generalTicketSalesOrderSummaryFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(generalTicketSalesOrderSummaryFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(generalTicketSalesOrderSummaryFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(generalTicketSalesOrderSummaryFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(generalTicketSalesOrderSummaryFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(generalTicketSalesOrderSummaryFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(generalTicketSalesOrderSummaryFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(generalTicketSalesOrderSummaryFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseOrderSummaryFragment_MembersInjector.injectResidentOfferManager(generalTicketSalesOrderSummaryFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        BaseOrderSummaryFragment_MembersInjector.injectRemoteConfiguration(generalTicketSalesOrderSummaryFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        BaseOrderSummaryFragment_MembersInjector.injectAppVersionUtils(generalTicketSalesOrderSummaryFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectResidentOfferManager(generalTicketSalesOrderSummaryFragment, (ResidentOfferManager) this.residentOfferManagerProvider2.get());
        injectLocationMonitor(generalTicketSalesOrderSummaryFragment, (l) this.locationMonitorProvider.get());
    }
}
