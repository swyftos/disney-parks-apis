package com.disney.wdpro.support.di;

import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class c0 implements tk0.e<r1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<com.disney.wdpro.support.ftue.e> ftueActionHelperProvider;
    private final z module;
    private final tk0.j<PermissionsRepository> repositoryProvider;

    private c0(z zVar, tk0.j<PermissionsRepository> jVar, tk0.j<com.disney.wdpro.support.ftue.e> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        this.module = zVar;
        this.repositoryProvider = jVar;
        this.ftueActionHelperProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
    }

    public static c0 a(z zVar, tk0.j<PermissionsRepository> jVar, tk0.j<com.disney.wdpro.support.ftue.e> jVar2, tk0.j<com.disney.wdpro.analytics.k> jVar3) {
        return new c0(zVar, jVar, jVar2, jVar3);
    }

    public static r1 c(z zVar, PermissionsRepository permissionsRepository, com.disney.wdpro.support.ftue.e eVar, com.disney.wdpro.analytics.k kVar) {
        return (r1) tk0.i.e(zVar.c(permissionsRepository, eVar, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (PermissionsRepository) this.repositoryProvider.get(), (com.disney.wdpro.support.ftue.e) this.ftueActionHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
