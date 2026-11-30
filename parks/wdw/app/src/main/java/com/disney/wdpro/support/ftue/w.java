package com.disney.wdpro.support.ftue;

import androidx.lifecycle.u1;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.support.ftue.y;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import javax.inject.Named;

/* JADX INFO: loaded from: classes12.dex */
public final class w<T extends y> implements im0.b<v<T>> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<e> ftueActionHelperProvider;
    private final jm0.j<k80.g> launcherRegistrationProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.support.permissions.a0> permissionsUtilProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<u1.c> viewModelFactoryProvider;

    public static <T extends y> void a(v<T> vVar, e eVar) {
        vVar.ftueActionHelper = eVar;
    }

    @Named("launcherRegistration")
    public static <T extends y> void b(v<T> vVar, k80.g gVar) {
        vVar.launcherRegistration = gVar;
    }

    public static <T extends y> void c(v<T> vVar, com.disney.wdpro.support.permissions.a0 a0Var) {
        vVar.permissionsUtil = a0Var;
    }
}
