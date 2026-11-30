package com.disney.wdpro.apcommerce.ui.fragments;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class ApDemographicInfoFragmentExt_MembersInjector implements sk0.b<ApDemographicInfoFragmentExt> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<APCommerceConfiguration> apCommerceConfigurationProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<PassesResourceManager> passesResourceManagerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;

    private ApDemographicInfoFragmentExt_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<PassesResourceManager> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.apCommerceConfigurationProvider = jVar9;
        this.passesResourceManagerProvider = jVar10;
    }

    public static sk0.b<ApDemographicInfoFragmentExt> create(j<StickyEventBus> jVar, j<k> jVar2, j<com.disney.wdpro.httpclient.authentication.f> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<km.b>> jVar6, j<km.c> jVar7, j<dagger.android.f<Object>> jVar8, j<APCommerceConfiguration> jVar9, j<PassesResourceManager> jVar10) {
        return new ApDemographicInfoFragmentExt_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectApCommerceConfiguration(ApDemographicInfoFragmentExt apDemographicInfoFragmentExt, APCommerceConfiguration aPCommerceConfiguration) {
        apDemographicInfoFragmentExt.apCommerceConfiguration = aPCommerceConfiguration;
    }

    public static void injectPassesResourceManager(ApDemographicInfoFragmentExt apDemographicInfoFragmentExt, PassesResourceManager passesResourceManager) {
        apDemographicInfoFragmentExt.passesResourceManager = passesResourceManager;
    }

    public void injectMembers(ApDemographicInfoFragmentExt apDemographicInfoFragmentExt) {
        com.disney.wdpro.commons.g.d(apDemographicInfoFragmentExt, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(apDemographicInfoFragmentExt, (k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(apDemographicInfoFragmentExt, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(apDemographicInfoFragmentExt, (o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(apDemographicInfoFragmentExt, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(apDemographicInfoFragmentExt, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(apDemographicInfoFragmentExt, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(apDemographicInfoFragmentExt, (dagger.android.f) this.androidInjectorProvider.get());
        injectApCommerceConfiguration(apDemographicInfoFragmentExt, (APCommerceConfiguration) this.apCommerceConfigurationProvider.get());
        injectPassesResourceManager(apDemographicInfoFragmentExt, (PassesResourceManager) this.passesResourceManagerProvider.get());
    }
}
