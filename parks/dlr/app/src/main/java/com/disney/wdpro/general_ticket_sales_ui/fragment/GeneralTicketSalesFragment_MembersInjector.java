package com.disney.wdpro.general_ticket_sales_ui.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseSelectionFragment_MembersInjector;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.managers.UniversalCheckoutDataManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseSelectionVASFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class GeneralTicketSalesFragment_MembersInjector implements sk0.b<GeneralTicketSalesFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PaymentsEnvironment> paymentsEnvironmentProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;
    private final j<ResidentOfferManager> residentOfferManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<x> timeProvider;
    private final j<x> timeProvider2;
    private final j<x> timeProvider3;
    private final j<UniversalCheckoutDataManager> universalCheckoutDataManagerProvider;

    private GeneralTicketSalesFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11, j<x> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<PaymentsEnvironment> jVar15, j<ProfileConfiguration> jVar16, j<UniversalCheckoutDataManager> jVar17) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.residentOfferManagerProvider = jVar9;
        this.timeProvider = jVar10;
        this.timeProvider2 = jVar11;
        this.timeProvider3 = jVar12;
        this.remoteConfigurationProvider = jVar13;
        this.appVersionUtilsProvider = jVar14;
        this.paymentsEnvironmentProvider = jVar15;
        this.profileConfigurationProvider = jVar16;
        this.universalCheckoutDataManagerProvider = jVar17;
    }

    public static sk0.b<GeneralTicketSalesFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<ResidentOfferManager> jVar9, j<x> jVar10, j<x> jVar11, j<x> jVar12, j<RemoteConfiguration> jVar13, j<com.disney.wdpro.commons.utils.a> jVar14, j<PaymentsEnvironment> jVar15, j<ProfileConfiguration> jVar16, j<UniversalCheckoutDataManager> jVar17) {
        return new GeneralTicketSalesFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17);
    }

    public static void injectAppVersionUtils(GeneralTicketSalesFragment generalTicketSalesFragment, com.disney.wdpro.commons.utils.a aVar) {
        generalTicketSalesFragment.appVersionUtils = aVar;
    }

    public static void injectPaymentsEnvironment(GeneralTicketSalesFragment generalTicketSalesFragment, PaymentsEnvironment paymentsEnvironment) {
        generalTicketSalesFragment.paymentsEnvironment = paymentsEnvironment;
    }

    public static void injectProfileConfiguration(GeneralTicketSalesFragment generalTicketSalesFragment, ProfileConfiguration profileConfiguration) {
        generalTicketSalesFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectRemoteConfiguration(GeneralTicketSalesFragment generalTicketSalesFragment, RemoteConfiguration remoteConfiguration) {
        generalTicketSalesFragment.remoteConfiguration = remoteConfiguration;
    }

    public static void injectTime(GeneralTicketSalesFragment generalTicketSalesFragment, x xVar) {
        generalTicketSalesFragment.time = xVar;
    }

    public static void injectUniversalCheckoutDataManager(GeneralTicketSalesFragment generalTicketSalesFragment, UniversalCheckoutDataManager universalCheckoutDataManager) {
        generalTicketSalesFragment.universalCheckoutDataManager = universalCheckoutDataManager;
    }

    public void injectMembers(GeneralTicketSalesFragment generalTicketSalesFragment) {
        com.disney.wdpro.commons.g.d(generalTicketSalesFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(generalTicketSalesFragment, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(generalTicketSalesFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(generalTicketSalesFragment, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(generalTicketSalesFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(generalTicketSalesFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(generalTicketSalesFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(generalTicketSalesFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseSelectionFragment_MembersInjector.injectResidentOfferManager(generalTicketSalesFragment, (ResidentOfferManager) this.residentOfferManagerProvider.get());
        BaseSelectionFragment_MembersInjector.injectTime(generalTicketSalesFragment, (x) this.timeProvider.get());
        BaseSelectionVASFragment_MembersInjector.injectTime(generalTicketSalesFragment, (x) this.timeProvider2.get());
        injectTime(generalTicketSalesFragment, (x) this.timeProvider3.get());
        injectRemoteConfiguration(generalTicketSalesFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(generalTicketSalesFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectPaymentsEnvironment(generalTicketSalesFragment, (PaymentsEnvironment) this.paymentsEnvironmentProvider.get());
        injectProfileConfiguration(generalTicketSalesFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectUniversalCheckoutDataManager(generalTicketSalesFragment, (UniversalCheckoutDataManager) this.universalCheckoutDataManagerProvider.get());
    }
}
