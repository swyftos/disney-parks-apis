package com.disney.wdpro.park;

import android.content.Context;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class i2 implements tk0.e<com.disney.wdpro.commons.deeplink.f> {
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.commons.deeplink.a0> defaultProvider;
    private final n1 module;
    private final tk0.j<Set<com.disney.wdpro.commons.deeplink.a0>> providersProvider;

    private i2(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.deeplink.a0> jVar2, tk0.j<Set<com.disney.wdpro.commons.deeplink.a0>> jVar3) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.defaultProvider = jVar2;
        this.providersProvider = jVar3;
    }

    public static i2 a(n1 n1Var, tk0.j<Context> jVar, tk0.j<com.disney.wdpro.commons.deeplink.a0> jVar2, tk0.j<Set<com.disney.wdpro.commons.deeplink.a0>> jVar3) {
        return new i2(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.deeplink.f c(n1 n1Var, Context context, com.disney.wdpro.commons.deeplink.a0 a0Var, Set<com.disney.wdpro.commons.deeplink.a0> set) {
        return (com.disney.wdpro.commons.deeplink.f) tk0.i.e(n1Var.T(context, a0Var, set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.f get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.deeplink.a0) this.defaultProvider.get(), (Set) this.providersProvider.get());
    }
}
