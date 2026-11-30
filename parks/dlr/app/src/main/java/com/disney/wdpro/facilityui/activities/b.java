package com.disney.wdpro.facilityui.activities;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public final class b implements sk0.b<EarlyAdmissionsOptionsActivity> {
    private final tk0.j<cm.a> adobeNotificationTrackingHelperProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<y0> facilityConfigProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final tk0.j<x> timeProvider;

    public static void a(EarlyAdmissionsOptionsActivity earlyAdmissionsOptionsActivity, y0 y0Var) {
        earlyAdmissionsOptionsActivity.facilityConfig = y0Var;
    }

    public static void b(EarlyAdmissionsOptionsActivity earlyAdmissionsOptionsActivity, com.disney.wdpro.commons.utils.l lVar) {
        earlyAdmissionsOptionsActivity.glueTextUtil = lVar;
    }
}
