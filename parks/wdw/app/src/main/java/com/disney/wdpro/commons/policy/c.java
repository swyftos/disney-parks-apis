package com.disney.wdpro.commons.policy;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import jm0.e;
import jm0.j;
import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: classes35.dex */
public final class c implements e<b> {
    private final j<kb0.b> ageSignalsManagerProvider;
    private final j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final j<l0> ioDispatcherProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private c(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<l0> jVar3, j<kb0.b> jVar4) {
        this.remoteConfigurationProvider = jVar;
        this.appVersionUtilsProvider = jVar2;
        this.ioDispatcherProvider = jVar3;
        this.ageSignalsManagerProvider = jVar4;
    }

    public static c a(j<RemoteConfiguration> jVar, j<com.disney.wdpro.commons.utils.a> jVar2, j<l0> jVar3, j<kb0.b> jVar4) {
        return new c(jVar, jVar2, jVar3, jVar4);
    }

    public static b c(RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, l0 l0Var, kb0.b bVar) {
        return new b(remoteConfiguration, aVar, l0Var, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (l0) this.ioDispatcherProvider.get(), (kb0.b) this.ageSignalsManagerProvider.get());
    }
}
