package com.disney.wdpro.android.mdx.fragments.cag_mep;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements im0.b<b> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CastAsGuestManager> castAsGuestManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.business.j> mdxProfileManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<ProfileManager> profileManagerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(b bVar, CastAsGuestManager castAsGuestManager) {
        bVar.castAsGuestManager = castAsGuestManager;
    }

    public static void b(b bVar, com.disney.wdpro.android.mdx.business.j jVar) {
        bVar.mdxProfileManager = jVar;
    }

    public static void c(b bVar, ProfileManager profileManager) {
        bVar.profileManager = profileManager;
    }

    public static void d(b bVar, com.disney.wdpro.android.mdx.views.f.a aVar) {
        bVar.progressDialogManager = aVar;
    }
}
