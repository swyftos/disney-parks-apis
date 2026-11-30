package com.disney.wdpro.park.settings;

import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class r implements tk0.e<q> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<u> parkLibSecretConfigProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;

    private r(tk0.j<RemoteConfiguration> jVar, tk0.j<u> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.remoteConfigurationProvider = jVar;
        this.parkLibSecretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static r a(tk0.j<RemoteConfiguration> jVar, tk0.j<u> jVar2, tk0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        return new r(jVar, jVar2, jVar3);
    }

    public static q c(RemoteConfiguration remoteConfiguration, u uVar, com.disney.wdpro.commons.utils.a aVar) {
        return new q(remoteConfiguration, uVar, aVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public q get() {
        return c((RemoteConfiguration) this.remoteConfigurationProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
