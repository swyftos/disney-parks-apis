package com.disney.wdpro.park.activities;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class a0 implements im0.b<PrivacyAndLegalFoundationActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.park.tutorial.e> genericMapPrivacyPermissionHandlerProvider;
    private final jm0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.x> timeProvider;

    public static void a(PrivacyAndLegalFoundationActivity privacyAndLegalFoundationActivity, com.disney.wdpro.park.tutorial.e eVar) {
        privacyAndLegalFoundationActivity.genericMapPrivacyPermissionHandler = eVar;
    }

    public static void b(PrivacyAndLegalFoundationActivity privacyAndLegalFoundationActivity, com.disney.wdpro.park.onetrust.e eVar) {
        privacyAndLegalFoundationActivity.oneTrustManager = eVar;
    }
}
