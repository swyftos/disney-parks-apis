package com.disney.wdpro.commons.di;

import androidx.lifecycle.u1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.squareup.otto.StickyEventBus;
import java.util.Optional;

/* JADX INFO: loaded from: classes35.dex */
public interface a {
    com.disney.wdpro.analytics.o a();

    u1.c b();

    Optional<dn.b> c();

    com.disney.wdpro.aligator.c.b d();

    dn.c e();

    vm.a f();

    com.disney.wdpro.analytics.k getAnalyticsHelper();

    AuthenticationManager getAuthenticationManager();

    v getReachabilityMonitor();

    StickyEventBus getStickyEventBus();
}
