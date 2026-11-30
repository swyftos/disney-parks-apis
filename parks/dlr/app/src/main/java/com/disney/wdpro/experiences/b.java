package com.disney.wdpro.experiences;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.experiences.plugins.h;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class b implements sk0.b<HybridExperiencesActivity> {
    private final j<cm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authManagerProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<h> loggerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;

    public static void a(HybridExperiencesActivity hybridExperiencesActivity, com.disney.wdpro.httpclient.authentication.f fVar) {
        hybridExperiencesActivity.authManager = fVar;
    }

    public static void b(HybridExperiencesActivity hybridExperiencesActivity, h hVar) {
        hybridExperiencesActivity.logger = hVar;
    }
}
