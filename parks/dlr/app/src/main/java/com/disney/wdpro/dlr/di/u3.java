package com.disney.wdpro.dlr.di;

import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.profile_ui.manager.ProfilePluginProvider;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class u3 implements tk0.e<ProfilePluginProvider> {
    private final tk0.j<u30.c> mepEnvironmentProvider;
    private final s3 module;
    private final tk0.j<Vendomatic> vendomaticProvider;

    private u3(s3 s3Var, tk0.j<u30.c> jVar, tk0.j<Vendomatic> jVar2) {
        this.module = s3Var;
        this.mepEnvironmentProvider = jVar;
        this.vendomaticProvider = jVar2;
    }

    public static u3 a(s3 s3Var, tk0.j<u30.c> jVar, tk0.j<Vendomatic> jVar2) {
        return new u3(s3Var, jVar, jVar2);
    }

    public static ProfilePluginProvider c(s3 s3Var, u30.c cVar, Vendomatic vendomatic) {
        return (ProfilePluginProvider) tk0.i.e(s3Var.b(cVar, vendomatic));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProfilePluginProvider get() {
        return c(this.module, (u30.c) this.mepEnvironmentProvider.get(), (Vendomatic) this.vendomaticProvider.get());
    }
}
