package com.disney.wdpro.park.checklist;

import android.view.accessibility.AccessibilityManager;
import androidx.lifecycle.u1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import yn.w;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements sk0.b<i> {
    private final tk0.j<AccessibilityManager> accessibilityManagerProvider;
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<w> glueTextRepositoryProvider;
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.dash.couchbase.o> parkLibLocalizationUtilsProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(i iVar, AccessibilityManager accessibilityManager) {
        iVar.accessibilityManager = accessibilityManager;
    }

    public static void b(i iVar, w wVar) {
        iVar.glueTextRepository = wVar;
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
