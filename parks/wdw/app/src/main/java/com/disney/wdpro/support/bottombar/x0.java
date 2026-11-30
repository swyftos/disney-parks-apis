package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.park.settings.b0;
import com.disney.wdpro.park.settings.q;
import com.disney.wdpro.park.settings.u;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class x0 implements e<b0> {
    private final j<a> appVersionUtilsProvider;
    private final j<q> implProvider;
    private final r0 module;
    private final j<u> parkLibSecretConfigProvider;
    private final j<RemoteConfiguration> remoteConfigurationProvider;

    private x0(r0 r0Var, j<q> jVar, j<RemoteConfiguration> jVar2, j<u> jVar3, j<a> jVar4) {
        this.module = r0Var;
        this.implProvider = jVar;
        this.remoteConfigurationProvider = jVar2;
        this.parkLibSecretConfigProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static x0 a(r0 r0Var, j<q> jVar, j<RemoteConfiguration> jVar2, j<u> jVar3, j<a> jVar4) {
        return new x0(r0Var, jVar, jVar2, jVar3, jVar4);
    }

    public static b0 c(r0 r0Var, q qVar, RemoteConfiguration remoteConfiguration, u uVar, a aVar) {
        return (b0) i.e(r0Var.f(qVar, remoteConfiguration, uVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public b0 get() {
        return c(this.module, (q) this.implProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (u) this.parkLibSecretConfigProvider.get(), (a) this.appVersionUtilsProvider.get());
    }
}
