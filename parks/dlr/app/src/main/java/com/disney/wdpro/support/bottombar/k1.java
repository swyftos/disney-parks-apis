package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import r30.SessionSyncFiltersConfig;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k1 implements e<SessionSyncFiltersConfig> {
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final c1 module;

    private k1(c1 c1Var, j<LiveConfigurations> jVar) {
        this.module = c1Var;
        this.liveConfigurationsProvider = jVar;
    }

    public static k1 a(c1 c1Var, j<LiveConfigurations> jVar) {
        return new k1(c1Var, jVar);
    }

    public static SessionSyncFiltersConfig c(c1 c1Var, LiveConfigurations liveConfigurations) {
        return (SessionSyncFiltersConfig) i.e(c1Var.e(liveConfigurations));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SessionSyncFiltersConfig get() {
        return c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
