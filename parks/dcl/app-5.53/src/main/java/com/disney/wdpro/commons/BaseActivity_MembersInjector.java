package com.disney.wdpro.commons;

import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.commons.settings.SecretConfig;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.MembersInjector;
import dagger.android.DispatchingAndroidInjector;
import java.util.Optional;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class BaseActivity_MembersInjector implements MembersInjector<BaseActivity> {
    public static void injectBus(BaseActivity baseActivity, StickyEventBus stickyEventBus) {
        baseActivity.bus = stickyEventBus;
    }

    public static void injectAuthenticationManager(BaseActivity baseActivity, AuthenticationManager authenticationManager) {
        baseActivity.authenticationManager = authenticationManager;
    }

    public static void injectNavigationListener(BaseActivity baseActivity, Navigator.NavigationListener navigationListener) {
        baseActivity.navigationListener = navigationListener;
    }

    public static void injectAnalyticsHelper(BaseActivity baseActivity, AnalyticsHelper analyticsHelper) {
        baseActivity.analyticsHelper = analyticsHelper;
    }

    public static void injectCrashHelper(BaseActivity baseActivity, CrashHelper crashHelper) {
        baseActivity.crashHelper = crashHelper;
    }

    public static void injectAdobeNotificationTrackingHelper(BaseActivity baseActivity, AdobeNotificationTrackingHelper adobeNotificationTrackingHelper) {
        baseActivity.adobeNotificationTrackingHelper = adobeNotificationTrackingHelper;
    }

    public static void injectAndroidInjector(BaseActivity baseActivity, DispatchingAndroidInjector<Object> dispatchingAndroidInjector) {
        baseActivity.androidInjector = dispatchingAndroidInjector;
    }

    public static void injectScreenReporter(BaseActivity baseActivity, Optional<ScreenReporter> optional) {
        baseActivity.screenReporter = optional;
    }

    public static void injectScreenReporterLifecycleObserver(BaseActivity baseActivity, ScreenReporterLifecycleObserver screenReporterLifecycleObserver) {
        baseActivity.screenReporterLifecycleObserver = screenReporterLifecycleObserver;
    }

    public static void injectSecretConfig(BaseActivity baseActivity, SecretConfig secretConfig) {
        baseActivity.secretConfig = secretConfig;
    }
}
