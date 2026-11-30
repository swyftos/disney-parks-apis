package com.disney.wdpro.android.mdx.application.di;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;

/* JADX INFO: loaded from: classes32.dex */
public final class y9 implements jm0.e<ProfilePluginProvider> {
    private final jm0.j<i40.c> mepEnvironmentProvider;
    private final w9 module;
    private final jm0.j<Vendomatic> vendomaticProvider;

    private y9(w9 w9Var, jm0.j<i40.c> jVar, jm0.j<Vendomatic> jVar2) {
        this.module = w9Var;
        this.mepEnvironmentProvider = jVar;
        this.vendomaticProvider = jVar2;
    }

    public static y9 a(w9 w9Var, jm0.j<i40.c> jVar, jm0.j<Vendomatic> jVar2) {
        return new y9(w9Var, jVar, jVar2);
    }

    public static ProfilePluginProvider c(w9 w9Var, i40.c cVar, Vendomatic vendomatic) {
        return (ProfilePluginProvider) jm0.i.e(w9Var.b(cVar, vendomatic));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfilePluginProvider get() {
        return c(this.module, (i40.c) this.mepEnvironmentProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}
