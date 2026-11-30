package com.disney.wdpro.park.activities;

import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class a0 implements sk0.b<PrivacyAndLegalFoundationActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.park.tutorial.e> genericMapPrivacyPermissionHandlerProvider;
    private final tk0.j<com.disney.wdpro.support.bottombar.i0> navigationBarStrategyProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.park.onetrust.e> oneTrustManagerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    public static void a(PrivacyAndLegalFoundationActivity privacyAndLegalFoundationActivity, com.disney.wdpro.park.tutorial.e eVar) {
        privacyAndLegalFoundationActivity.genericMapPrivacyPermissionHandler = eVar;
    }

    public static void b(PrivacyAndLegalFoundationActivity privacyAndLegalFoundationActivity, com.disney.wdpro.park.onetrust.e eVar) {
        privacyAndLegalFoundationActivity.oneTrustManager = eVar;
    }
}
