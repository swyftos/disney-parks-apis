package zo;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements im0.b<f> {
    private final j<k> analyticsHelperProvider;
    private final j<dagger.android.f<Object>> androidInjectorProvider;
    private final j<AuthenticationManager> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.facilityui.adapters.a> fastPassAvailabilityListAdapterProvider;
    private final j<l> glueTextUtilProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<dn.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<dn.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    public static void a(f fVar, com.disney.wdpro.facilityui.adapters.a aVar) {
        fVar.fastPassAvailabilityListAdapter = aVar;
    }

    public static void b(f fVar, l lVar) {
        fVar.glueTextUtil = lVar;
    }

    public static void c(f fVar, u1.c cVar) {
        fVar.viewModelFactory = cVar;
    }
}
