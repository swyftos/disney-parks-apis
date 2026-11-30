package com.disney.wdpro.wayfindingui.ui.activities;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facilityui.maps.r;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.bottombar.i0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes30.dex */
public final class c implements im0.b<LocationSelectionActivity> {
    private final j<vm.a> adobeNotificationTrackingHelperProvider;
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<l> glueTextUtilProvider;
    private final j<com.disney.wdpro.commons.monitor.l> locationMonitorProvider;
    private final j<r> mapConfigurationProvider;
    private final j<com.disney.wdpro.facilityui.maps.provider.j> mapStatusProvider;
    private final j<i0> navigationBarStrategyProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<com.disney.wdpro.commons.settings.f> secretConfigProvider;
    private final j<x> timeProvider;

    public static void a(LocationSelectionActivity locationSelectionActivity, l lVar) {
        locationSelectionActivity.glueTextUtil = lVar;
    }

    public static void b(LocationSelectionActivity locationSelectionActivity, com.disney.wdpro.commons.monitor.l lVar) {
        locationSelectionActivity.locationMonitor = lVar;
    }

    public static void c(LocationSelectionActivity locationSelectionActivity, r rVar) {
        locationSelectionActivity.mapConfiguration = rVar;
    }

    public static void d(LocationSelectionActivity locationSelectionActivity, com.disney.wdpro.facilityui.maps.provider.j jVar) {
        locationSelectionActivity.mapStatus = jVar;
    }
}
