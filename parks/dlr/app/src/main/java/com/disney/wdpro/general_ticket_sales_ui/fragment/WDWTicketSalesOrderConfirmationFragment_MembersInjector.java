package com.disney.wdpro.general_ticket_sales_ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class WDWTicketSalesOrderConfirmationFragment_MembersInjector implements sk0.b<WDWTicketSalesOrderConfirmationFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private WDWTicketSalesOrderConfirmationFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<ResidentOfferManager> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.remoteConfigurationProvider = jVar9;
        this.appVersionUtilsProvider = jVar10;
        this.residentOfferManagerProvider = jVar11;
    }

    public static sk0.b<WDWTicketSalesOrderConfirmationFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<ResidentOfferManager> jVar11) {
        return new WDWTicketSalesOrderConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectResidentOfferManager(WDWTicketSalesOrderConfirmationFragment wDWTicketSalesOrderConfirmationFragment, ResidentOfferManager residentOfferManager) {
        wDWTicketSalesOrderConfirmationFragment.residentOfferManager = residentOfferManager;
    }

    public void injectMembers(WDWTicketSalesOrderConfirmationFragment wDWTicketSalesOrderConfirmationFragment) {
        com.disney.wdpro.commons.g.d(wDWTicketSalesOrderConfirmationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(wDWTicketSalesOrderConfirmationFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(wDWTicketSalesOrderConfirmationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(wDWTicketSalesOrderConfirmationFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(wDWTicketSalesOrderConfirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(wDWTicketSalesOrderConfirmationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(wDWTicketSalesOrderConfirmationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(wDWTicketSalesOrderConfirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseConfirmationManagerFragment_MembersInjector.injectRemoteConfiguration(wDWTicketSalesOrderConfirmationFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        BaseConfirmationManagerFragment_MembersInjector.injectAppVersionUtils(wDWTicketSalesOrderConfirmationFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectResidentOfferManager(wDWTicketSalesOrderConfirmationFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
    }
}
