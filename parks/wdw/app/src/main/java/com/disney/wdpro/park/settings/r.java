package com.disney.wdpro.park.settings;

import com.disney.wdpro.commons.config.RemoteConfiguration;

/* JADX INFO: loaded from: classes22.dex */
public final class r implements jm0.e<q> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<u> parkLibSecretConfigProvider;
    private final jm0.j<RemoteConfiguration> remoteConfigurationProvider;

    private r(jm0.j<RemoteConfiguration> jVar, jm0.j<u> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
        this.remoteConfigurationProvider = jVar;
        this.parkLibSecretConfigProvider = jVar2;
        this.appVersionUtilsProvider = jVar3;
    }

    public static r a(jm0.j<RemoteConfiguration> jVar, jm0.j<u> jVar2, jm0.j<com.disney.wdpro.commons.utils.a> jVar3) {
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
