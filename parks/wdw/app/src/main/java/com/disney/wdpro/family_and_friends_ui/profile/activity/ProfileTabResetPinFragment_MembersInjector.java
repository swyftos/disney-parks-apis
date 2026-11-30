package com.disney.wdpro.family_and_friends_ui.profile.activity;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.commons.g;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class ProfileTabResetPinFragment_MembersInjector implements im0.b<ProfileTabResetPinFragment> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<ProfileConfiguration> profileConfigurationProvider;
    private final j<ResetPinManager> resetPinManagerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<t> timeTrackerProvider;

    private ProfileTabResetPinFragment_MembersInjector(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<ProfileConfiguration> jVar9, j<ResetPinManager> jVar10, j<t> jVar11) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.profileConfigurationProvider = jVar9;
        this.resetPinManagerProvider = jVar10;
        this.timeTrackerProvider = jVar11;
    }

    public static im0.b<ProfileTabResetPinFragment> create(j<StickyEventBus> jVar, j<k> jVar2, j<AuthenticationManager> jVar3, j<o> jVar4, j<com.disney.wdpro.aligator.c.b> jVar5, j<Optional<dn.b>> jVar6, j<dn.c> jVar7, j<f<Object>> jVar8, j<ProfileConfiguration> jVar9, j<ResetPinManager> jVar10, j<t> jVar11) {
        return new ProfileTabResetPinFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static void injectProfileConfiguration(ProfileTabResetPinFragment profileTabResetPinFragment, ProfileConfiguration profileConfiguration) {
        profileTabResetPinFragment.profileConfiguration = profileConfiguration;
    }

    public static void injectResetPinManager(ProfileTabResetPinFragment profileTabResetPinFragment, ResetPinManager resetPinManager) {
        profileTabResetPinFragment.resetPinManager = resetPinManager;
    }

    public static void injectTimeTracker(ProfileTabResetPinFragment profileTabResetPinFragment, t tVar) {
        profileTabResetPinFragment.timeTracker = tVar;
    }

    public void injectMembers(ProfileTabResetPinFragment profileTabResetPinFragment) {
        g.d(profileTabResetPinFragment, (StickyEventBus) this.busProvider.get());
        g.a(profileTabResetPinFragment, (k) this.analyticsHelperProvider.get());
        g.c(profileTabResetPinFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        g.e(profileTabResetPinFragment, (o) this.crashHelperProvider.get());
        g.f(profileTabResetPinFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        g.g(profileTabResetPinFragment, (Optional) this.screenReporterProvider.get());
        g.h(profileTabResetPinFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        g.b(profileTabResetPinFragment, (f) this.androidInjectorProvider.get());
        injectProfileConfiguration(profileTabResetPinFragment, (ProfileConfiguration) this.profileConfigurationProvider.get());
        injectResetPinManager(profileTabResetPinFragment, (ResetPinManager) this.resetPinManagerProvider.get());
        injectTimeTracker(profileTabResetPinFragment, (t) this.timeTrackerProvider.get());
    }
}
