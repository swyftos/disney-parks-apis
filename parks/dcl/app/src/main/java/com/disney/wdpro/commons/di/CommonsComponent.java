package com.disney.wdpro.commons.di;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.adobe.AdobeNotificationTrackingHelper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.commons.screenreporter.ScreenReporter;
import com.disney.wdpro.commons.screenreporter.ScreenReporterLifecycleObserver;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.Subcomponent;
import java.util.Optional;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface CommonsComponent {
    AdobeNotificationTrackingHelper getAdobeNotificationTrackingHelper();

    AnalyticsHelper getAnalyticsHelper();

    AuthenticationManager getAuthenticationManager();

    CrashHelper getCrashHelper();

    Navigator.NavigationListener getNavigationListener();

    ReachabilityMonitor getReachabilityMonitor();

    Optional<ScreenReporter> getScreenReporter();

    ScreenReporterLifecycleObserver getScreenReporterLifecycleObserver();

    StickyEventBus getStickyEventBus();

    ViewModelProvider.Factory getViewModelFactory();
}
