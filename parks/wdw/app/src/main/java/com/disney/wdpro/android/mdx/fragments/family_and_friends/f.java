package com.disney.wdpro.android.mdx.fragments.family_and_friends;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class f implements im0.b<e> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.android.mdx.business.e> friendManagerProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<com.disney.wdpro.android.mdx.views.f.a> progressDialogManagerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;

    public static void a(e eVar, com.disney.wdpro.android.mdx.business.e eVar2) {
        eVar.friendManager = eVar2;
    }

    public static void b(e eVar, com.disney.wdpro.android.mdx.views.f.a aVar) {
        eVar.progressDialogManager = aVar;
    }
}
