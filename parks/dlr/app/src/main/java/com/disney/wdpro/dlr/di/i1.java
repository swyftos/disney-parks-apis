package com.disney.wdpro.dlr.di;

import com.disney.wdpro.dlr.settings.DLRSecretConfig;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
public final class i1 implements tk0.e<List<com.disney.wdpro.httpclient.w>> {
    private final a1 module;
    private final tk0.j<DLRSecretConfig> secretConfigProvider;

    private i1(a1 a1Var, tk0.j<DLRSecretConfig> jVar) {
        this.module = a1Var;
        this.secretConfigProvider = jVar;
    }

    public static i1 a(a1 a1Var, tk0.j<DLRSecretConfig> jVar) {
        return new i1(a1Var, jVar);
    }

    public static List<com.disney.wdpro.httpclient.w> c(a1 a1Var, DLRSecretConfig dLRSecretConfig) {
        return (List) tk0.i.e(a1Var.j(dLRSecretConfig));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.httpclient.w> get() {
        return c(this.module, (DLRSecretConfig) this.secretConfigProvider.get());
    }
}
