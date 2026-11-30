package com.disney.wdpro.park.activities;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.park.fragments.r4;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class b0 implements im0.b<SettingsActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<r4> settingsFragmentProvider;

    public static void a(SettingsActivity settingsActivity, r4 r4Var) {
        settingsActivity.settingsFragment = r4Var;
    }
}
