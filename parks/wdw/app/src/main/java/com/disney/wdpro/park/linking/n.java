package com.disney.wdpro.park.linking;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes22.dex */
public final class n implements im0.b<m> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final jm0.j<com.disney.wdpro.support.util.w> mediaTypeUtilProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static void a(m mVar, com.disney.wdpro.commons.utils.l lVar) {
        mVar.glueTextUtil = lVar;
    }

    public static void b(m mVar, com.disney.wdpro.support.util.w wVar) {
        mVar.mediaTypeUtil = wVar;
    }

    public static void c(m mVar, u1.c cVar) {
        mVar.viewModelFactory = cVar;
    }
}
