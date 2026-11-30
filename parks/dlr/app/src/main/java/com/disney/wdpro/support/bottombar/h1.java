package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.LiveConfigurations;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class h1 implements e<Boolean> {
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final c1 module;

    private h1(c1 c1Var, j<LiveConfigurations> jVar) {
        this.module = c1Var;
        this.liveConfigurationsProvider = jVar;
    }

    public static h1 a(c1 c1Var, j<LiveConfigurations> jVar) {
        return new h1(c1Var, jVar);
    }

    public static boolean c(c1 c1Var, LiveConfigurations liveConfigurations) {
        return c1Var.b(liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get() {
        return Boolean.valueOf(c(this.module, (LiveConfigurations) this.liveConfigurationsProvider.get()));
    }
}
