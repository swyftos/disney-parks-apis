package com.disney.wdpro.commons.di;

import androidx.lifecycle.ViewModelProvider;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.analytics.CrashHelper;
import com.disney.wdpro.commons.monitor.ReachabilityMonitor;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface CommonsComponent {
    AnalyticsHelper getAnalyticsHelper();

    AuthenticationManager getAuthenticationManager();

    CrashHelper getCrashHelper();

    Navigator.NavigationListener getNavigationListener();

    ReachabilityMonitor getReachabilityMonitor();

    StickyEventBus getStickyEventBus();

    ViewModelProvider.Factory getViewModelFactory();
}
