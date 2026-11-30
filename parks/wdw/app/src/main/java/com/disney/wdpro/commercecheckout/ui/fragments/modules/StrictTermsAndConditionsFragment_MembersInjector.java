package com.disney.wdpro.commercecheckout.ui.fragments.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment_MembersInjector;
import com.disney.wdpro.commercecheckout.ui.managers.CheckoutResourceManager;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public final class StrictTermsAndConditionsFragment_MembersInjector implements im0.b<StrictTermsAndConditionsFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CheckoutResourceManager> checkoutResourceManagerProvider;
    private final jm0.j<CheckoutResourceManager> checkoutResourceManagerProvider2;
    private final jm0.j<com.disney.wdpro.commons.j> commonsEnvironmentProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private StrictTermsAndConditionsFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<CheckoutResourceManager> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<com.disney.wdpro.commons.j> jVar13) {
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

    public static im0.b<StrictTermsAndConditionsFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<CheckoutResourceManager> jVar9, jm0.j<CheckoutResourceManager> jVar10, jm0.j<RemoteConfiguration> jVar11, jm0.j<com.disney.wdpro.commons.utils.a> jVar12, jm0.j<com.disney.wdpro.commons.j> jVar13) {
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
        com.disney.wdpro.commons.g.c(strictTermsAndConditionsFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(strictTermsAndConditionsFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(strictTermsAndConditionsFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(strictTermsAndConditionsFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(strictTermsAndConditionsFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(strictTermsAndConditionsFragment, (dagger.android.f) this.androidInjectorProvider.get());
        CommerceFragment_MembersInjector.injectCheckoutResourceManager(strictTermsAndConditionsFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider.get());
        injectCheckoutResourceManager(strictTermsAndConditionsFragment, (CheckoutResourceManager) this.checkoutResourceManagerProvider2.get());
        injectRemoteConfiguration(strictTermsAndConditionsFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(strictTermsAndConditionsFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
        injectCommonsEnvironment(strictTermsAndConditionsFragment, (com.disney.wdpro.commons.j) this.commonsEnvironmentProvider.get());
    }
}
