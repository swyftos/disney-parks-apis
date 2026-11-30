package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment_MembersInjector;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class RegisteredGuestDetailFragment_MembersInjector implements sk0.b<RegisteredGuestDetailFragment> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private RegisteredGuestDetailFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<RemoteConfiguration> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.remoteConfigurationProvider = jVar10;
        this.appVersionUtilsProvider = jVar11;
    }

    public static sk0.b<RegisteredGuestDetailFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<FriendManager> jVar9, tk0.j<RemoteConfiguration> jVar10, tk0.j<com.disney.wdpro.commons.utils.a> jVar11) {
        return new RegisteredGuestDetailFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAppVersionUtils(RegisteredGuestDetailFragment registeredGuestDetailFragment, com.disney.wdpro.commons.utils.a aVar) {
        registeredGuestDetailFragment.appVersionUtils = aVar;
    }

    public static void injectRemoteConfiguration(RegisteredGuestDetailFragment registeredGuestDetailFragment, RemoteConfiguration remoteConfiguration) {
        registeredGuestDetailFragment.remoteConfiguration = remoteConfiguration;
    }

    public void injectMembers(RegisteredGuestDetailFragment registeredGuestDetailFragment) {
        com.disney.wdpro.commons.g.d(registeredGuestDetailFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(registeredGuestDetailFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(registeredGuestDetailFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(registeredGuestDetailFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(registeredGuestDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(registeredGuestDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(registeredGuestDetailFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(registeredGuestDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseGuestDetailFragment_MembersInjector.injectFriendManager(registeredGuestDetailFragment, (FriendManager) this.friendManagerProvider.get());
        injectRemoteConfiguration(registeredGuestDetailFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(registeredGuestDetailFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
