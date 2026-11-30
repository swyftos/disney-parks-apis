package com.disney.wdpro.family_and_friends_ui.ui.activity;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.family_and_friends_ui.util.GuestConnectionMethodsFlutterRouting;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes4.dex */
public final class FriendDetailActivity_MembersInjector implements im0.b<FriendDetailActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FnfEmbedIntentProvider> flutterIntentProvider;
    private final j<FnfEmbedCompletionHandler> fnfEmbedCompletionHandlerProvider;
    private final j<GuestConnectionMethodsFlutterRouting> guestConnectionMethodsFlutterRoutingProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private FriendDetailActivity_MembersInjector(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<GuestConnectionMethodsFlutterRouting> jVar13, j<FnfEmbedIntentProvider> jVar14, j<FnfEmbedCompletionHandler> jVar15) {
        this.busProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.navigationListenerProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.adobeNotificationTrackingHelperProvider = jVar6;
        this.androidInjectorProvider = jVar7;
        this.screenReporterProvider = jVar8;
        this.screenReporterLifecycleObserverProvider = jVar9;
        this.secretConfigProvider = jVar10;
        this.timeProvider = jVar11;
        this.navigationBarStrategyProvider = jVar12;
        this.guestConnectionMethodsFlutterRoutingProvider = jVar13;
        this.flutterIntentProvider = jVar14;
        this.fnfEmbedCompletionHandlerProvider = jVar15;
    }

    public static im0.b<FriendDetailActivity> create(j<StickyEventBus> jVar, j<AuthenticationManager> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<vm.a> jVar6, j<f<Object>> jVar7, j<Optional<dn.b>> jVar8, j<dn.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<GuestConnectionMethodsFlutterRouting> jVar13, j<FnfEmbedIntentProvider> jVar14, j<FnfEmbedCompletionHandler> jVar15) {
        return new FriendDetailActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15);
    }

    public static void injectFlutterIntentProvider(FriendDetailActivity friendDetailActivity, FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        friendDetailActivity.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    public static void injectFnfEmbedCompletionHandler(FriendDetailActivity friendDetailActivity, FnfEmbedCompletionHandler fnfEmbedCompletionHandler) {
        friendDetailActivity.fnfEmbedCompletionHandler = fnfEmbedCompletionHandler;
    }

    public static void injectGuestConnectionMethodsFlutterRouting(FriendDetailActivity friendDetailActivity, GuestConnectionMethodsFlutterRouting guestConnectionMethodsFlutterRouting) {
        friendDetailActivity.guestConnectionMethodsFlutterRouting = guestConnectionMethodsFlutterRouting;
    }

    public void injectMembers(FriendDetailActivity friendDetailActivity) {
        e.e(friendDetailActivity, (StickyEventBus) this.busProvider.get());
        e.d(friendDetailActivity, (AuthenticationManager) this.authenticationManagerProvider.get());
        e.g(friendDetailActivity, (c.b) this.navigationListenerProvider.get());
        e.b(friendDetailActivity, (k) this.analyticsHelperProvider.get());
        e.f(friendDetailActivity, (o) this.crashHelperProvider.get());
        e.a(friendDetailActivity, (vm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(friendDetailActivity, (f) this.androidInjectorProvider.get());
        e.h(friendDetailActivity, (Optional) this.screenReporterProvider.get());
        e.i(friendDetailActivity, (dn.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(friendDetailActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(friendDetailActivity, (x) this.timeProvider.get());
        g.a(friendDetailActivity, (i0) this.navigationBarStrategyProvider.get());
        injectGuestConnectionMethodsFlutterRouting(friendDetailActivity, (GuestConnectionMethodsFlutterRouting) this.guestConnectionMethodsFlutterRoutingProvider.get());
        injectFlutterIntentProvider(friendDetailActivity, (FnfEmbedIntentProvider) this.flutterIntentProvider.get());
        injectFnfEmbedCompletionHandler(friendDetailActivity, (FnfEmbedCompletionHandler) this.fnfEmbedCompletionHandlerProvider.get());
    }
}
