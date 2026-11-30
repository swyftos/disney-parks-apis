package com.disney.wdpro.hawkeye.ui.hub.manage.change_theme;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements im0.b<HawkeyeChangeThemeModalActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<n> parkAppConfigurationProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    public static void a(HawkeyeChangeThemeModalActivity hawkeyeChangeThemeModalActivity, n nVar) {
        hawkeyeChangeThemeModalActivity.parkAppConfiguration = nVar;
    }
}
