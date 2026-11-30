package com.disney.wdpro.park.onetrust;

import com.disney.wdpro.commons.config.LiveConfigurations;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class k implements tk0.e<j> {
    private final tk0.j<LiveConfigurations> liveConfigurationsProvider;

    private k(tk0.j<LiveConfigurations> jVar) {
        this.liveConfigurationsProvider = jVar;
    }

    public static k a(tk0.j<LiveConfigurations> jVar) {
        return new k(jVar);
    }

    public static j c(LiveConfigurations liveConfigurations) {
        return new j(liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
