package vl;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes33.dex */
public final class c implements im0.b<com.disney.wdpro.android.mdx.morescreen.landing.a> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    public static void a(com.disney.wdpro.android.mdx.morescreen.landing.a aVar, u1.c cVar) {
        aVar.viewModelFactory = cVar;
    }
}
