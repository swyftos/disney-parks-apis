package com.disney.wdpro.support.di;

import android.content.Context;
import androidx.lifecycle.r1;
import com.disney.wdpro.facility.feature.permissions.PermissionsRepository;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class e0 implements tk0.e<r1> {
    private final tk0.j<com.disney.wdpro.analytics.k> analyticsHelperProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.support.ftue.e> ftueActionHelperProvider;
    private final z module;
    private final tk0.j<PermissionsRepository> repositoryProvider;

    private e0(z zVar, tk0.j<Context> jVar, tk0.j<PermissionsRepository> jVar2, tk0.j<com.disney.wdpro.support.ftue.e> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4) {
        this.module = zVar;
        this.contextProvider = jVar;
        this.repositoryProvider = jVar2;
        this.ftueActionHelperProvider = jVar3;
        this.analyticsHelperProvider = jVar4;
    }

    public static e0 a(z zVar, tk0.j<Context> jVar, tk0.j<PermissionsRepository> jVar2, tk0.j<com.disney.wdpro.support.ftue.e> jVar3, tk0.j<com.disney.wdpro.analytics.k> jVar4) {
        return new e0(zVar, jVar, jVar2, jVar3, jVar4);
    }

    public static r1 c(z zVar, Context context, PermissionsRepository permissionsRepository, com.disney.wdpro.support.ftue.e eVar, com.disney.wdpro.analytics.k kVar) {
        return (r1) tk0.i.e(zVar.e(context, permissionsRepository, eVar, kVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (Context) this.contextProvider.get(), (PermissionsRepository) this.repositoryProvider.get(), (com.disney.wdpro.support.ftue.e) this.ftueActionHelperProvider.get(), (com.disney.wdpro.analytics.k) this.analyticsHelperProvider.get());
    }
}
