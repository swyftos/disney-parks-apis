package com.disney.wdpro.support.bottombar;

import androidx.lifecycle.u1;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class j implements sk0.b<i> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<com.disney.wdpro.commons.utils.l> glueTextUtilProvider;
    private final tk0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static void a(i iVar, com.disney.wdpro.commons.utils.l lVar) {
        iVar.glueTextUtil = lVar;
    }

    @Named("ioDispatcher")
    public static void b(i iVar, kotlinx.coroutines.l0 l0Var) {
        iVar.ioDispatcher = l0Var;
    }

    public static void c(i iVar, u1.c cVar) {
        iVar.viewModelFactory = cVar;
    }
}
