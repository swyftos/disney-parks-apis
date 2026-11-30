package com.disney.wdpro.support.ftue.full_stack.multi;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.support.permissions.a0;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class f implements sk0.b<d> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.support.ftue.e> ftueActionHelperProvider;
    private final j<k70.g> launcherRegistrationProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<a0> permissionsUtilProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;
    private final j<u1.c> viewModelProviderFactoryProvider;

    public static void a(d dVar, u1.c cVar) {
        dVar.viewModelProviderFactory = cVar;
    }
}
