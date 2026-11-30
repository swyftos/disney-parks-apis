package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.profile_ui.identity.IdentityClient;
import i40.d;
import jm0.e;
import jm0.i;
import jm0.j;
import ko.m;
import z80.b;

/* JADX INFO: loaded from: classes22.dex */
public final class e0 implements e<com.disney.wdpro.park.domain.interactors.e> {
    private final j<IdentityClient> identityClientProvider;
    private final j<b> mapFeatureToggleProvider;
    private final w module;
    private final j<m> preferencesApiClientProvider;
    private final j<d> preferencesEnvironmentProvider;

    private e0(w wVar, j<m> jVar, j<b> jVar2, j<d> jVar3, j<IdentityClient> jVar4) {
        this.module = wVar;
        this.preferencesApiClientProvider = jVar;
        this.mapFeatureToggleProvider = jVar2;
        this.preferencesEnvironmentProvider = jVar3;
        this.identityClientProvider = jVar4;
    }

    public static e0 a(w wVar, j<m> jVar, j<b> jVar2, j<d> jVar3, j<IdentityClient> jVar4) {
        return new e0(wVar, jVar, jVar2, jVar3, jVar4);
    }

    public static com.disney.wdpro.park.domain.interactors.e c(w wVar, m mVar, b bVar, d dVar, IdentityClient identityClient) {
        return (com.disney.wdpro.park.domain.interactors.e) i.e(wVar.h(mVar, bVar, dVar, identityClient));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.domain.interactors.e get() {
        return c(this.module, (m) this.preferencesApiClientProvider.get(), (b) this.mapFeatureToggleProvider.get(), (d) this.preferencesEnvironmentProvider.get(), (IdentityClient) this.identityClientProvider.get());
    }
}
