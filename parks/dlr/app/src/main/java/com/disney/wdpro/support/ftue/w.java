package com.disney.wdpro.support.ftue;

import androidx.lifecycle.u1;
import com.disney.wdpro.support.ftue.y;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class w<T extends y> implements sk0.b<v<T>> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final tk0.j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final tk0.j<StickyEventBus> busProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<e> ftueActionHelperProvider;
    private final tk0.j<k70.g> launcherRegistrationProvider;
    private final tk0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final tk0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final tk0.j<km.c> screenReporterLifecycleObserverProvider;
    private final tk0.j<Optional<km.b>> screenReporterProvider;
    private final tk0.j<u1.c> viewModelFactoryProvider;

    public static <T extends y> void a(v<T> vVar, e eVar) {
        vVar.ftueActionHelper = eVar;
    }

    @Named("launcherRegistration")
    public static <T extends y> void b(v<T> vVar, k70.g gVar) {
        vVar.launcherRegistration = gVar;
    }

    public static <T extends y> void c(v<T> vVar, com.disney.wdpro.support.permissions.a0 a0Var) {
        vVar.permissionsUtil = a0Var;
    }
}
