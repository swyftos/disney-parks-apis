package com.disney.wdpro.family_and_friends_ui.ui.activity;

import com.disney.wdpro.aligator.c;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.e;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.family_and_friends_ui.flutter.FnfEmbedIntentProvider;
import com.disney.wdpro.family_and_friends_ui.flutter.ui.FnfEmbedCompletionHandler;
import com.disney.wdpro.support.activities.g;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class FriendLandingActivity_MembersInjector implements sk0.b<FriendLandingActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<FnfEmbedIntentProvider> flutterIntentProvider;
    private final j<FnfEmbedCompletionHandler> fnfEmbedCompletionHandlerProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    private FriendLandingActivity_MembersInjector(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FnfEmbedIntentProvider> jVar13, j<FnfEmbedCompletionHandler> jVar14) {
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
        this.flutterIntentProvider = jVar13;
        this.fnfEmbedCompletionHandlerProvider = jVar14;
    }

    public static sk0.b<FriendLandingActivity> create(j<StickyEventBus> jVar, j<com.disney.wdpro.httpclient.authentication.f> jVar2, j<c.b> jVar3, j<k> jVar4, j<o> jVar5, j<cm.a> jVar6, j<f<Object>> jVar7, j<Optional<km.b>> jVar8, j<km.c> jVar9, j<com.disney.wdpro.commons.settings.f> jVar10, j<x> jVar11, j<i0> jVar12, j<FnfEmbedIntentProvider> jVar13, j<FnfEmbedCompletionHandler> jVar14) {
        return new FriendLandingActivity_MembersInjector(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14);
    }

    public static void injectFlutterIntentProvider(FriendLandingActivity friendLandingActivity, FnfEmbedIntentProvider fnfEmbedIntentProvider) {
        friendLandingActivity.flutterIntentProvider = fnfEmbedIntentProvider;
    }

    public static void injectFnfEmbedCompletionHandler(FriendLandingActivity friendLandingActivity, FnfEmbedCompletionHandler fnfEmbedCompletionHandler) {
        friendLandingActivity.fnfEmbedCompletionHandler = fnfEmbedCompletionHandler;
    }

    public void injectMembers(FriendLandingActivity friendLandingActivity) {
        e.e(friendLandingActivity, (StickyEventBus) this.busProvider.get());
        e.d(friendLandingActivity, (com.disney.wdpro.httpclient.authentication.f) this.authenticationManagerProvider.get());
        e.g(friendLandingActivity, (c.b) this.navigationListenerProvider.get());
        e.b(friendLandingActivity, (k) this.analyticsHelperProvider.get());
        e.f(friendLandingActivity, (o) this.crashHelperProvider.get());
        e.a(friendLandingActivity, (cm.a) this.adobeNotificationTrackingHelperProvider.get());
        e.c(friendLandingActivity, (f) this.androidInjectorProvider.get());
        e.h(friendLandingActivity, (Optional) this.screenReporterProvider.get());
        e.i(friendLandingActivity, (km.c) this.screenReporterLifecycleObserverProvider.get());
        e.j(friendLandingActivity, (com.disney.wdpro.commons.settings.f) this.secretConfigProvider.get());
        g.b(friendLandingActivity, (x) this.timeProvider.get());
        g.a(friendLandingActivity, (i0) this.navigationBarStrategyProvider.get());
        injectFlutterIntentProvider(friendLandingActivity, (FnfEmbedIntentProvider) this.flutterIntentProvider.get());
        injectFnfEmbedCompletionHandler(friendLandingActivity, (FnfEmbedCompletionHandler) this.fnfEmbedCompletionHandlerProvider.get());
    }
}
