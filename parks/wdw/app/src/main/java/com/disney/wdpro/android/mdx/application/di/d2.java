package com.disney.wdpro.android.mdx.application.di;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes32.dex */
public final class d2 implements jm0.e<c2> {
    private final jm0.j<AuthenticationManager> authenticationManagerProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.m> facilityRepositoryProvider;
    private final jm0.j<com.disney.wdpro.facilityui.manager.m> facilityTypeContainerProvider;
    private final jm0.j<com.disney.wdpro.park.finder.b> finderConfigurationProvider;
    private final jm0.j<c5> mdxConfigProvider;
    private final jm0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private d2(jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<oo.m> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar4, jm0.j<com.disney.wdpro.park.finder.b> jVar5, jm0.j<com.disney.wdpro.commons.n> jVar6, jm0.j<AuthenticationManager> jVar7) {
        this.contextProvider = jVar;
        this.mdxConfigProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.facilityTypeContainerProvider = jVar4;
        this.finderConfigurationProvider = jVar5;
        this.parkAppConfigurationProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
    }

    public static d2 a(jm0.j<Context> jVar, jm0.j<c5> jVar2, jm0.j<oo.m> jVar3, jm0.j<com.disney.wdpro.facilityui.manager.m> jVar4, jm0.j<com.disney.wdpro.park.finder.b> jVar5, jm0.j<com.disney.wdpro.commons.n> jVar6, jm0.j<AuthenticationManager> jVar7) {
        return new d2(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static c2 c(Context context, c5 c5Var, im0.a<oo.m> aVar, com.disney.wdpro.facilityui.manager.m mVar, com.disney.wdpro.park.finder.b bVar, com.disney.wdpro.commons.n nVar, AuthenticationManager authenticationManager) {
        return new c2(context, c5Var, aVar, mVar, bVar, nVar, authenticationManager);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c2 get() {
        return c((Context) this.contextProvider.get(), (c5) this.mdxConfigProvider.get(), jm0.d.c(this.facilityRepositoryProvider), (com.disney.wdpro.facilityui.manager.m) this.facilityTypeContainerProvider.get(), (com.disney.wdpro.park.finder.b) this.finderConfigurationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get());
    }
}
