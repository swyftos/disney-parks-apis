package com.disney.wdpro.park;

import android.content.Context;
import java.util.Set;

/* JADX INFO: loaded from: classes22.dex */
public final class h2 implements jm0.e<com.disney.wdpro.commons.deeplink.f> {
    private final jm0.j<Context> contextProvider;
    private final jm0.j<com.disney.wdpro.commons.deeplink.c0> defaultProvider;
    private final n1 module;
    private final jm0.j<Set<com.disney.wdpro.commons.deeplink.c0>> providersProvider;

    private h2(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.deeplink.c0> jVar2, jm0.j<Set<com.disney.wdpro.commons.deeplink.c0>> jVar3) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.defaultProvider = jVar2;
        this.providersProvider = jVar3;
    }

    public static h2 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.commons.deeplink.c0> jVar2, jm0.j<Set<com.disney.wdpro.commons.deeplink.c0>> jVar3) {
        return new h2(n1Var, jVar, jVar2, jVar3);
    }

    public static com.disney.wdpro.commons.deeplink.f c(n1 n1Var, Context context, com.disney.wdpro.commons.deeplink.c0 c0Var, Set<com.disney.wdpro.commons.deeplink.c0> set) {
        return (com.disney.wdpro.commons.deeplink.f) jm0.i.e(n1Var.S(context, c0Var, set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.f get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.commons.deeplink.c0) this.defaultProvider.get(), (Set) this.providersProvider.get());
    }
}
