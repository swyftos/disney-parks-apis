package com.disney.wdpro.android.mdx.fragments.cag_mep;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class b0 implements im0.b<a0> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.business.b> avatarManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    public static void a(a0 a0Var, com.disney.wdpro.android.mdx.business.b bVar) {
        a0Var.avatarManager = bVar;
    }

    public static void b(a0 a0Var, com.disney.wdpro.android.mdx.views.f.a aVar) {
        a0Var.progressDialogManager = aVar;
    }

    public static void c(a0 a0Var, Vendomatic vendomatic) {
        a0Var.vendomatic = vendomatic;
    }
}
