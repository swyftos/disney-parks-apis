package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;

/* JADX INFO: loaded from: classes32.dex */
public final class f3 implements jm0.e<DineSearchCalendarDaysAndResort.SearchConfig> {
    private final w2 module;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private f3(w2 w2Var, jm0.j<RemoteConfiguration> jVar) {
        this.module = w2Var;
        this.remoteConfigurationProvider = jVar;
    }

    public static f3 a(w2 w2Var, jm0.j<RemoteConfiguration> jVar) {
        return new f3(w2Var, jVar);
    }

    public static DineSearchCalendarDaysAndResort.SearchConfig c(w2 w2Var, RemoteConfiguration remoteConfiguration) {
        return (DineSearchCalendarDaysAndResort.SearchConfig) jm0.i.e(w2Var.i(remoteConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineSearchCalendarDaysAndResort.SearchConfig get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
