package com.disney.wdpro.commons.policy;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import kotlinx.coroutines.l0;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class c implements e<b> {
    private final j<ca0.b> ageSignalsManagerProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private c(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<l0> jVar3, j<ca0.b> jVar4) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.ioDispatcherProvider = jVar3;
        this.ageSignalsManagerProvider = jVar4;
    }

    public static c a(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<l0> jVar3, j<ca0.b> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, l0 l0Var, ca0.b bVar) {
        return new b(remoteConfiguration, aVar, l0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (l0) this.ioDispatcherProvider.get(), (ca0.b) this.ageSignalsManagerProvider.get());
    }
}
