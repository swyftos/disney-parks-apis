package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.dash.dao.x0;
import com.disney.wdpro.dash.dash_secure.c0;
import com.disney.wdpro.park.dashboard.utils.a;
import java.util.Optional;
import jm0.e;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class k implements e<c0> {
    private final j<a> channelHelperProvider;
    private final j<Optional<com.disney.wdpro.dash.dash_secure.k>> dashSecureManagerProvider;
    private final i module;
    private final j<x0> secureRepositoryProvider;

    private k(i iVar, j<x0> jVar, j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar2, j<a> jVar3) {
        this.module = iVar;
        this.secureRepositoryProvider = jVar;
        this.dashSecureManagerProvider = jVar2;
        this.channelHelperProvider = jVar3;
    }

    public static k a(i iVar, j<x0> jVar, j<Optional<com.disney.wdpro.dash.dash_secure.k>> jVar2, j<a> jVar3) {
        return new k(iVar, jVar, jVar2, jVar3);
    }

    public static c0 c(i iVar, x0 x0Var, Optional<com.disney.wdpro.dash.dash_secure.k> optional, a aVar) {
        return (c0) i.e(iVar.c(x0Var, optional, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (x0) this.secureRepositoryProvider.get(), (Optional) this.dashSecureManagerProvider.get(), (a) this.channelHelperProvider.get());
    }
}
