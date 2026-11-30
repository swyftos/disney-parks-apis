package com.disney.wdpro.park;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes22.dex */
public final class x3 implements jm0.e<List<com.disney.wdpro.support.bottombar.k>> {
    private final jm0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final jm0.j<Context> contextProvider;
    private final jm0.j<oo.q> finderConfigurationRepositoryProvider;
    private final n1 module;
    private final jm0.j<com.disney.wdpro.park.splash.f> splashAnimationHelperProvider;

    private x3(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.splash.f> jVar2, jm0.j<oo.q> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        this.module = n1Var;
        this.contextProvider = jVar;
        this.splashAnimationHelperProvider = jVar2;
        this.finderConfigurationRepositoryProvider = jVar3;
        this.appVersionUtilsProvider = jVar4;
    }

    public static x3 a(n1 n1Var, jm0.j<Context> jVar, jm0.j<com.disney.wdpro.park.splash.f> jVar2, jm0.j<oo.q> jVar3, jm0.j<com.disney.wdpro.commons.utils.a> jVar4) {
        return new x3(n1Var, jVar, jVar2, jVar3, jVar4);
    }

    public static List<com.disney.wdpro.support.bottombar.k> c(n1 n1Var, Context context, com.disney.wdpro.park.splash.f fVar, oo.q qVar, com.disney.wdpro.commons.utils.a aVar) {
        return (List) jm0.i.e(n1Var.I0(context, fVar, qVar, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<com.disney.wdpro.support.bottombar.k> get() {
        return c(this.module, (Context) this.contextProvider.get(), (com.disney.wdpro.park.splash.f) this.splashAnimationHelperProvider.get(), (oo.q) this.finderConfigurationRepositoryProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get());
    }
}
