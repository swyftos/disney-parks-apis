package com.disney.wdpro.commons.viewmodels;

import androidx.lifecycle.u1;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.squareup.otto.StickyEventBus;
import dagger.android.f;
import java.util.Optional;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c<V> implements sk0.b<b<V>> {
    private final j<k> analyticsHelperProvider;
    private final j<f<Object>> androidInjectorProvider;
    private final j<com.disney.wdpro.httpclient.authentication.f> authenticationManagerProvider;
    private final j<StickyEventBus> busProvider;
    private final j<o> crashHelperProvider;
    private final j<com.disney.wdpro.aligator.c.b> navigationListenerProvider;
    private final j<km.c> screenReporterLifecycleObserverProvider;
    private final j<Optional<km.b>> screenReporterProvider;
    private final j<u1.c> viewModelFactoryProvider;

    public static <V> void a(b<V> bVar, u1.c cVar) {
        bVar.viewModelFactory = cVar;
    }
}
