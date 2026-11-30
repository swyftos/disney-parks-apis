package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.ui.fragment.base.BaseGuestDetailFragment_MembersInjector;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class RegisteredGuestDetailFragment_MembersInjector implements im0.b<RegisteredGuestDetailFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendManager> friendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private RegisteredGuestDetailFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11) {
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

    public static im0.b<RegisteredGuestDetailFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<RemoteConfiguration> jVar10, jm0.j<com.disney.wdpro.commons.utils.a> jVar11) {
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
        com.disney.wdpro.commons.g.c(registeredGuestDetailFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(registeredGuestDetailFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(registeredGuestDetailFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(registeredGuestDetailFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(registeredGuestDetailFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(registeredGuestDetailFragment, (dagger.android.f) this.androidInjectorProvider.get());
        BaseGuestDetailFragment_MembersInjector.injectFriendManager(registeredGuestDetailFragment, (FriendManager) this.friendManagerProvider.get());
        injectRemoteConfiguration(registeredGuestDetailFragment, (RemoteConfiguration) this.remoteConfigurationProvider.get());
        injectAppVersionUtils(registeredGuestDetailFragment, (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
