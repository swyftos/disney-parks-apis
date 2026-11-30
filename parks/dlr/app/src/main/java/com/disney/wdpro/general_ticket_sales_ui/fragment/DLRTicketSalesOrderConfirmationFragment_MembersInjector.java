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
public final class DLRTicketSalesOrderConfirmationFragment_MembersInjector implements sk0.b<DLRTicketSalesOrderConfirmationFragment> {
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

    private DLRTicketSalesOrderConfirmationFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<ResidentOfferManager> jVar11) {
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

    public static sk0.b<DLRTicketSalesOrderConfirmationFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<RemoteConfiguration> jVar9, j<com.disney.wdpro.commons.utils.a> jVar10, j<ResidentOfferManager> jVar11) {
        return new DLRTicketSalesOrderConfirmationFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectResidentOfferManager(DLRTicketSalesOrderConfirmationFragment dLRTicketSalesOrderConfirmationFragment, ResidentOfferManager residentOfferManager) {
        dLRTicketSalesOrderConfirmationFragment.residentOfferManager = residentOfferManager;
    }

    public void injectMembers(DLRTicketSalesOrderConfirmationFragment dLRTicketSalesOrderConfirmationFragment) {
        com.disney.wdpro.commons.g.d(dLRTicketSalesOrderConfirmationFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(dLRTicketSalesOrderConfirmationFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(dLRTicketSalesOrderConfirmationFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(dLRTicketSalesOrderConfirmationFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(dLRTicketSalesOrderConfirmationFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(dLRTicketSalesOrderConfirmationFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(dLRTicketSalesOrderConfirmationFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(dLRTicketSalesOrderConfirmationFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseConfirmationManagerFragment_MembersInjector.injectRemoteConfiguration(dLRTicketSalesOrderConfirmationFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        BaseConfirmationManagerFragment_MembersInjector.injectAppVersionUtils(dLRTicketSalesOrderConfirmationFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectResidentOfferManager(dLRTicketSalesOrderConfirmationFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
    }
}
