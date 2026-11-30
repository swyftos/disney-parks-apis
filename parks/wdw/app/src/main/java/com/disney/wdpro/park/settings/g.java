package com.disney.wdpro.park.settings;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes22.dex */
public final class g implements jm0.e<f> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.park.dashboard.h> dashboardCacheProvider;
    private final jm0.j<ScheduledExecutorService> scheduledExecutorServiceProvider;

    private g(jm0.j<ScheduledExecutorService> jVar, jm0.j<com.disney.wdpro.park.dashboard.h> jVar2, jm0.j<Context> jVar3) {
        this.scheduledExecutorServiceProvider = jVar;
        this.dashboardCacheProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static g a(jm0.j<ScheduledExecutorService> jVar, jm0.j<com.disney.wdpro.park.dashboard.h> jVar2, jm0.j<Context> jVar3) {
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
