package com.disney.wdpro.support.ftue;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes12.dex */
public final class h implements im0.b<FtueActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.m> locationSettingsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<u1.c> viewModelProviderFactoryProvider;

    @Named("locationSettingsDefault")
    public static void a(FtueActivity ftueActivity, com.disney.wdpro.support.permissions.m mVar) {
        ftueActivity.locationSettings = mVar;
    }

    public static void b(FtueActivity ftueActivity, u1.c cVar) {
        ftueActivity.viewModelProviderFactory = cVar;
    }
}
