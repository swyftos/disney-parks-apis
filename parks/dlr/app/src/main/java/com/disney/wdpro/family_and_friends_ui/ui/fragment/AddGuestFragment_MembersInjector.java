package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.analytics.AddAGuestAnalyticsHelper;
import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class AddGuestFragment_MembersInjector implements sk0.b<AddGuestFragment> {
    private final tk0.j<AddAGuestAnalyticsHelper> addAGuestAnalyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<FriendManager> friendManagerProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<ProfileConfiguration> profileConfigurationProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;

    private AddGuestFragment_MembersInjector(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<ProfileConfiguration> jVar9, tk0.j<FriendManager> jVar10, tk0.j<AddAGuestAnalyticsHelper> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.profileConfigurationProvider = jVar9;
        this.friendManagerProvider = jVar10;
        this.addAGuestAnalyticsHelperProvider = jVar11;
    }

    public static sk0.b<AddGuestFragment> create(tk0.j<StickyEventBus> jVar, tk0.j<com.disney.wdpro.analytics.k> jVar2, tk0.j<com.disney.wdpro.httpclient.authentication.f> jVar3, tk0.j<com.disney.wdpro.analytics.o> jVar4, tk0.j<com.disney.wdpro.aligator.c.b> jVar5, tk0.j<Optional<km.b>> jVar6, tk0.j<km.c> jVar7, tk0.j<dagger.android.f<Object>> jVar8, tk0.j<ProfileConfiguration> jVar9, tk0.j<FriendManager> jVar10, tk0.j<AddAGuestAnalyticsHelper> jVar11) {
        return new AddGuestFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectAddAGuestAnalyticsHelper(AddGuestFragment addGuestFragment, AddAGuestAnalyticsHelper addAGuestAnalyticsHelper) {
        addGuestFragment.addAGuestAnalyticsHelper = addAGuestAnalyticsHelper;
    }

    public static void injectFriendManager(AddGuestFragment addGuestFragment, FriendManager friendManager) {
        addGuestFragment.friendManager = friendManager;
    }

    public static void injectProfileConfiguration(AddGuestFragment addGuestFragment, ProfileConfiguration profileConfiguration) {
        addGuestFragment.profileConfiguration = profileConfiguration;
    }

    public void injectMembers(AddGuestFragment addGuestFragment) {
        com.disney.wdpro.commons.g.d(addGuestFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(addGuestFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(addGuestFragment, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(addGuestFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(addGuestFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(addGuestFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(addGuestFragment, (km.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(addGuestFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectProfileConfiguration(addGuestFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectFriendManager(addGuestFragment, (FriendManager) this.friendManagerProvider.get());
        injectAddAGuestAnalyticsHelper(addGuestFragment, (AddAGuestAnalyticsHelper) this.addAGuestAnalyticsHelperProvider.get());
    }
}
