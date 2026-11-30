package com.disney.wdpro.park.settings;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class g implements tk0.e<f> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final tk0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;

    private g(tk0.j<ScheduledExecutorService> jVar, tk0.j<com.disney.wdpro.park.dashboard.h> jVar2, tk0.j<Context> jVar3) {
        this.scheduledExecutorServiceProvider = jVar;
        this.dashboardCacheProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static g a(tk0.j<ScheduledExecutorService> jVar, tk0.j<com.disney.wdpro.park.dashboard.h> jVar2, tk0.j<Context> jVar3) {
        return new g(jVar, jVar2, jVar3);
    }

    public static f c(Provider<ScheduledExecutorService> provider, com.disney.wdpro.park.dashboard.h hVar, Context context) {
        return new f(provider, hVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c(this.scheduledExecutorServiceProvider, (com.disney.wdpro.park.dashboard.h) this.dashboardCacheProvider.get(), (Context) this.contextProvider.get());
    }
}
