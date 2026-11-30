package com.disney.wdpro.async_messaging.salesforce;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class j implements sk0.b<SalesForceActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<u> badgeCounterViewModelProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<ml.c> firebaseDelegateProvider;
    private final tk0.j<l0> ioDispatcherProvider;
    private final tk0.j<com.disney.wdpro.async_messaging.analytics.d> liveChatAnalyticsProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<l0> mainDispatcherProvider;
    private final tk0.j<i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(SalesForceActivity salesForceActivity, u uVar) {
        salesForceActivity.badgeCounterViewModel = uVar;
    }

    public static void b(SalesForceActivity salesForceActivity, ml.c cVar) {
        salesForceActivity.firebaseDelegate = cVar;
    }

    @Named("ioDispatcher")
    public static void c(SalesForceActivity salesForceActivity, l0 l0Var) {
        salesForceActivity.ioDispatcher = l0Var;
    }

    public static void d(SalesForceActivity salesForceActivity, com.disney.wdpro.async_messaging.analytics.d dVar) {
        salesForceActivity.liveChatAnalytics = dVar;
    }

    public static void e(SalesForceActivity salesForceActivity, LiveConfigurations liveConfigurations) {
        salesForceActivity.liveConfigurations = liveConfigurations;
    }

    @Named("mainDispatcher")
    public static void f(SalesForceActivity salesForceActivity, l0 l0Var) {
        salesForceActivity.mainDispatcher = l0Var;
    }

    public static void g(SalesForceActivity salesForceActivity, u1.c cVar) {
        salesForceActivity.viewModelFactory = cVar;
    }
}
