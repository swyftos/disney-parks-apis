package com.disney.wdpro.android.mdx.fragments.cag_mep;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.profile_ui.manager.CastAsGuestManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class s implements im0.b<r> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<CastAsGuestManager> castAsGuestManagerProvider;
    private final jm0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.business.e> mFriendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(r rVar, CastAsGuestManager castAsGuestManager) {
        rVar.castAsGuestManager = castAsGuestManager;
    }

    public static void b(r rVar, com.disney.wdpro.android.mdx.business.e eVar) {
        rVar.mFriendManager = eVar;
    }

    public static void c(r rVar, com.disney.wdpro.android.mdx.views.f.a aVar) {
        rVar.progressDialogManager = aVar;
    }
}
