package com.disney.wdpro.park.checklist;

import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import oo.x;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements im0.b<i> {
    private final jm0.j<AccessibilityManager> accessibilityManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<x> glueTextRepositoryProvider;
    private final jm0.j<LiveConfigurations> liveConfigurationsProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(i iVar, AccessibilityManager accessibilityManager) {
        iVar.accessibilityManager = accessibilityManager;
    }

    public static void b(i iVar, x xVar) {
        iVar.glueTextRepository = xVar;
    }

    public static void c(i iVar, LiveConfigurations liveConfigurations) {
        iVar.liveConfigurations = liveConfigurations;
    }

    public static void d(i iVar, com.disney.wdpro.dash.couchbase.o oVar) {
        iVar.parkLibLocalizationUtils = oVar;
    }

    public static void e(i iVar, u1.c cVar) {
        iVar.viewModelFactory = cVar;
    }
}
