package com.disney.wdpro.commons.di;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.monitor.v;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public interface a {
    com.disney.wdpro.analytics.o a();

    u1.c b();

    Optional<km.b> c();

    com.disney.wdpro.aligator.c.b d();

    km.c e();

    cm.a f();

    com.disney.wdpro.analytics.k getAnalyticsHelper();

    com.disney.wdpro.httpclient.authentication.f getAuthenticationManager();

    v getReachabilityMonitor();

    StickyEventBus getStickyEventBus();
}
