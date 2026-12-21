package com.disney.wdpro.commons;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import java.util.Optional;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BaseFragment_MembersInjector implements MembersInjector<BaseFragment> {
    public static void injectBus(BaseFragment baseFragment, StickyEventBus stickyEventBus) {
        baseFragment.bus = stickyEventBus;
    }

    public static void injectAnalyticsHelper(BaseFragment baseFragment, AnalyticsHelper analyticsHelper) {
        baseFragment.analyticsHelper = analyticsHelper;
    }

    public static void injectAuthenticationManager(BaseFragment baseFragment, AuthenticationManager authenticationManager) {
        baseFragment.authenticationManager = authenticationManager;
    }

    public static void injectCrashHelper(BaseFragment baseFragment, CrashHelper crashHelper) {
        baseFragment.crashHelper = crashHelper;
    }

    public static void injectNavigationListener(BaseFragment baseFragment, Navigator.NavigationListener navigationListener) {
        baseFragment.navigationListener = navigationListener;
    }

    public static void injectScreenReporter(BaseFragment baseFragment, Optional<ScreenReporter> optional) {
        baseFragment.screenReporter = optional;
    }

    public static void injectScreenReporterLifecycleObserver(BaseFragment baseFragment, ScreenReporterLifecycleObserver screenReporterLifecycleObserver) {
        baseFragment.screenReporterLifecycleObserver = screenReporterLifecycleObserver;
    }

    public static void injectAndroidInjector(BaseFragment baseFragment, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        baseFragment.androidInjector = dispatchingAndroidInjector;
    }
}
