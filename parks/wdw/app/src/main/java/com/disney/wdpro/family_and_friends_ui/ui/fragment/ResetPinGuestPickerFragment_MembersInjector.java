package com.disney.wdpro.family_and_friends_ui.ui.fragment;

import com.disney.wdpro.family_and_friends_ui.manager.FriendManager;
import com.disney.wdpro.family_and_friends_ui.manager.ResetPinManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class ResetPinGuestPickerFragment_MembersInjector implements im0.b<ResetPinGuestPickerFragment> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<FriendManager> friendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ResetPinManager> resetPinManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    private ResetPinGuestPickerFragment_MembersInjector(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<ResetPinManager> jVar10) {
        this.busProvider = jVar;
        this.analyticsHelperProvider = jVar2;
        this.authenticationManagerProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.navigationListenerProvider = jVar5;
        this.screenReporterProvider = jVar6;
        this.screenReporterLifecycleObserverProvider = jVar7;
        this.androidInjectorProvider = jVar8;
        this.friendManagerProvider = jVar9;
        this.resetPinManagerProvider = jVar10;
    }

    public static im0.b<ResetPinGuestPickerFragment> create(jm0.j<StickyEventBus> jVar, jm0.j<com.disney.wdpro.analytics.k> jVar2, jm0.j<AuthenticationManager> jVar3, jm0.j<com.disney.wdpro.analytics.o> jVar4, jm0.j<com.disney.wdpro.aligator.c.b> jVar5, jm0.j<Optional<dn.b>> jVar6, jm0.j<dn.c> jVar7, jm0.j<dagger.android.f<Object>> jVar8, jm0.j<FriendManager> jVar9, jm0.j<ResetPinManager> jVar10) {
        return new ResetPinGuestPickerFragment_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static void injectFriendManager(ResetPinGuestPickerFragment resetPinGuestPickerFragment, FriendManager friendManager) {
        resetPinGuestPickerFragment.friendManager = friendManager;
    }

    public static void injectResetPinManager(ResetPinGuestPickerFragment resetPinGuestPickerFragment, ResetPinManager resetPinManager) {
        resetPinGuestPickerFragment.resetPinManager = resetPinManager;
    }

    public void injectMembers(ResetPinGuestPickerFragment resetPinGuestPickerFragment) {
        com.disney.wdpro.commons.g.d(resetPinGuestPickerFragment, (StickyEventBus) this.busProvider.get());
        com.disney.wdpro.commons.g.a(resetPinGuestPickerFragment, (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
        com.disney.wdpro.commons.g.c(resetPinGuestPickerFragment, (AuthenticationManager) this.authenticationManagerProvider.get());
        com.disney.wdpro.commons.g.e(resetPinGuestPickerFragment, (com.disney.wdpro.analytics.o) this.crashHelperProvider.get());
        com.disney.wdpro.commons.g.f(resetPinGuestPickerFragment, (com.disney.wdpro.aligator.c.b) this.navigationListenerProvider.get());
        com.disney.wdpro.commons.g.g(resetPinGuestPickerFragment, (Optional) this.screenReporterProvider.get());
        com.disney.wdpro.commons.g.h(resetPinGuestPickerFragment, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        com.disney.wdpro.commons.g.b(resetPinGuestPickerFragment, (dagger.android.f) this.androidInjectorProvider.get());
        injectFriendManager(resetPinGuestPickerFragment, (FriendManager) this.friendManagerProvider.get());
        injectResetPinManager(resetPinGuestPickerFragment, (ResetPinManager) this.resetPinManagerProvider.get());
    }
}
