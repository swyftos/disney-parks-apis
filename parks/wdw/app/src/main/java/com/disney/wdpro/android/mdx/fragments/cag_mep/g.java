package com.disney.wdpro.android.mdx.fragments.cag_mep;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class g implements im0.b<f> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CastAsGuestManager> castAsGuestManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;
    private final jm0.j<Vendomatic> vendomaticProvider;

    public static void a(f fVar, CastAsGuestManager castAsGuestManager) {
        fVar.castAsGuestManager = castAsGuestManager;
    }

    public static void b(f fVar, com.disney.wdpro.android.mdx.views.f.a aVar) {
        fVar.progressDialogManager = aVar;
    }

    public static void c(f fVar, Vendomatic vendomatic) {
        fVar.vendomatic = vendomatic;
    }
}
