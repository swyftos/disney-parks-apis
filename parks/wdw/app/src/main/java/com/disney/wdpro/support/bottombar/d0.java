package com.disney.wdpro.support.bottombar;

import com.disney.wdpro.park.domain.interactors.c;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import i40.d;
import jm0.e;
import jm0.i;
import jm0.j;
import ko.m;

/* JADX INFO: loaded from: classes22.dex */
public final class d0 implements e<c> {
    private final j<IdentityClient> identityClientProvider;
    private final w module;
    private final j<m> preferencesApiClientProvider;
    private final j<d> preferencesEnvironmentProvider;

    private d0(w wVar, j<m> jVar, j<d> jVar2, j<IdentityClient> jVar3) {
        this.module = wVar;
        this.preferencesApiClientProvider = jVar;
        this.preferencesEnvironmentProvider = jVar2;
        this.identityClientProvider = jVar3;
    }

    public static d0 a(w wVar, j<m> jVar, j<d> jVar2, j<IdentityClient> jVar3) {
        return new d0(wVar, jVar, jVar2, jVar3);
    }

    public static c c(w wVar, m mVar, d dVar, IdentityClient identityClient) {
        return (c) i.e(wVar.g(mVar, dVar, identityClient));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c(this.module, (m) this.preferencesApiClientProvider.get(), (d) this.preferencesEnvironmentProvider.get(), (IdentityClient) this.identityClientProvider.get());
    }
}
