package com.disney.wdpro.facilityui.activities;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements im0.b<ParkHoursActivity> {
    private final jm0.j<vm.a> adobeNotificationTrackingHelperProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<y0> facilityConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<i0> navigationBarStrategyProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final jm0.j<x> timeProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(ParkHoursActivity parkHoursActivity, y0 y0Var) {
        parkHoursActivity.facilityConfig = y0Var;
    }

    public static void b(ParkHoursActivity parkHoursActivity, com.disney.wdpro.commons.utils.l lVar) {
        parkHoursActivity.glueTextUtil = lVar;
    }

    public static void c(ParkHoursActivity parkHoursActivity, u1.c cVar) {
        parkHoursActivity.viewModelFactory = cVar;
    }
}
