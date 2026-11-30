package com.disney.wdpro.android.mdx.fragments.add_guest;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes33.dex */
public final class m implements im0.b<l> {
    private final jm0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final jm0.j<dagger.android.f<Object>> androidInjectorProvider;
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<StickyEventBus> busProvider;
    private final jm0.j<o> crashHelperProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.business.e> friendManagerProvider;
    private final jm0.j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final jm0.j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final jm0.j<dn.c> screenReporterLifecycleObserverProvider;
    private final jm0.j<Optional<dn.b>> screenReporterProvider;

    public static void a(l lVar, com.disney.wdpro.android.mdx.business.e eVar) {
        lVar.friendManager = eVar;
    }

    public static void b(l lVar, com.disney.wdpro.android.mdx.views.f.a aVar) {
        lVar.progressDialogManager = aVar;
    }
}
