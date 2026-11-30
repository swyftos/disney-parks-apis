package com.disney.wdpro.async_messaging.salesforce;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.badging.u;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes33.dex */
public final class j implements im0.b<SalesForceActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<u> badgeCounterViewModelProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<fm.c> firebaseDelegateProvider;
    private final jm0.j<l0> ioDispatcherProvider;
    private final jm0.j<com.disney.wdpro.async_messaging.analytics.d> liveChatAnalyticsProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<l0> mainDispatcherProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(SalesForceActivity salesForceActivity, u uVar) {
        salesForceActivity.badgeCounterViewModel = uVar;
    }

    public static void b(SalesForceActivity salesForceActivity, fm.c cVar) {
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
