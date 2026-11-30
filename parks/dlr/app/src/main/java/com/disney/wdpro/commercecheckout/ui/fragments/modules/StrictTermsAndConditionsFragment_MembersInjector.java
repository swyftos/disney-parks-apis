package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment_MembersInjector;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class StrictTermsAndConditionsFragment_MembersInjector implements sk0.b<StrictTermsAndConditionsFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final tk0.j<CheckoutResourceManager> checkoutResourceManagerProvider2;
    private final tk0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private StrictTermsAndConditionsFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<CheckoutResourceManager> jVar10, tk0.j<RemoteConfiguration> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12, tk0.j<com.disney.wdpro.commons.j> jVar13) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.checkoutResourceManagerProvider = jVar9;
        this.checkoutResourceManagerProvider2 = jVar10;
        this.remoteConfigurationProvider = jVar11;
        this.appVersionUtilsProvider = jVar12;
        this.commonsEnvironmentProvider = jVar13;
    }

    public static sk0.b<StrictTermsAndConditionsFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<CheckoutResourceManager> jVar9, tk0.j<CheckoutResourceManager> jVar10, tk0.j<RemoteConfiguration> jVar11, tk0.j<com.disney.wdpro.commons.utils.a> jVar12, tk0.j<com.disney.wdpro.commons.j> jVar13) {
        return new StrictTermsAndConditionsFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13);
    }

    public static void injectAppVersionUtils(StrictTermsAndConditionsFragment strictTermsAndConditionsFragment, com.disney.wdpro.commons.utils.a aVar) {
        strictTermsAndConditionsFragment.appVersionUtils = aVar;
    }

    public static void injectCheckoutResourceManager(StrictTermsAndConditionsFragment strictTermsAndConditionsFragment, CheckoutResourceManager checkoutResourceManager) {
        strictTermsAndConditionsFragment.checkoutResourceManager = checkoutResourceManager;
    }

    public static void injectCommonsEnvironment(StrictTermsAndConditionsFragment strictTermsAndConditionsFragment, com.disney.wdpro.commons.j jVar) {
        strictTermsAndConditionsFragment.commonsEnvironment = jVar;
    }

    public static void injectRemoteConfiguration(StrictTermsAndConditionsFragment strictTermsAndConditionsFragment, RemoteConfiguration remoteConfiguration) {
        strictTermsAndConditionsFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(StrictTermsAndConditionsFragment strictTermsAndConditionsFragment) {
        com.disney.wdpro.commons.g.d(strictTermsAndConditionsFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(strictTermsAndConditionsFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(strictTermsAndConditionsFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(strictTermsAndConditionsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(strictTermsAndConditionsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(strictTermsAndConditionsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(strictTermsAndConditionsFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(strictTermsAndConditionsFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(strictTermsAndConditionsFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectCheckoutResourceManager(strictTermsAndConditionsFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider2.get());
        injectRemoteConfiguration(strictTermsAndConditionsFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(strictTermsAndConditionsFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommonsEnvironment(strictTermsAndConditionsFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
