package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.dine.service.manager.searchcalendar.DineSearchCalendarDaysAndResort;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class g6 implements tk0.e<DineSearchCalendarDaysAndResort.SearchConfig> {
    private final y5 module;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private g6(y5 y5Var, tk0.j<RemoteConfiguration> jVar) {
        this.module = y5Var;
        this.remoteConfigurationProvider = jVar;
    }

    public static g6 a(y5 y5Var, tk0.j<RemoteConfiguration> jVar) {
        return new g6(y5Var, jVar);
    }

    public static DineSearchCalendarDaysAndResort.SearchConfig c(y5 y5Var, RemoteConfiguration remoteConfiguration) {
        return (DineSearchCalendarDaysAndResort.SearchConfig) tk0.i.e(y5Var.h(remoteConfiguration));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public DineSearchCalendarDaysAndResort.SearchConfig get() {
        return c(this.module, (RemoteConfiguration) this.remoteConfigurationProvider.get());
    }
}
